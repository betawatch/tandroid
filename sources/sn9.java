// default package

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class sn9 extends vm9 implements fwb, oub, fn9, us3 {
    public final RadialProgress2 E;
    public final ImageReceiver F;
    public final en9 G;
    public final int H;
    public final int I;
    public final int J;
    public int K;
    public int L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public byte Q;
    public StaticLayout R;
    public StaticLayout S;
    public eq9 T;
    public pa7 U;
    public TLRPC.Document V;
    public int W;
    public boolean a0;
    public int b0;
    public final int n;
    public final iwb r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public sn9(int i, iwb iwbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = bm.M(10.0f);
        this.I = M;
        int M2 = bm.M(44.0f);
        this.J = M2;
        this.K = bm.M(16.0f);
        this.L = bm.M(16.0f);
        this.W = -1;
        this.b0 = lxb.b;
        this.n = i;
        this.r = iwbVar;
        setWillNotDraw(false);
        setMinimumHeight(bm.M(66.0f));
        this.H = ws3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, iwbVar);
        this.E = radialProgress2;
        radialProgress2.setCircleRadius(bm.M(24.0f));
        int i2 = this.K;
        radialProgress2.p(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.F = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.q0(bm.M(6.0f));
        en9 en9Var = new en9(context, iwbVar, new n19(this, (byte) 5));
        this.G = en9Var;
        addView(en9Var.a, k1f.e(-2, -2, 51));
        updateColors();
    }

    @Override // us3
    public final void C(boolean z) {
        n(true);
    }

    @Override // us3
    public final void O(String str) {
        this.E.o(true, 1.0f);
        n(true);
    }

    @Override // fn9
    public final boolean a(int i, int i2) {
        return this.G.f(i, i2);
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.lg));
    }

    @Override // fn9
    public final void b() {
        this.G.i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.G.c(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        int i2 = this.b0;
        int i3 = lxb.b;
        if (i2 != i3) {
            this.b0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.E;
                iwb iwbVar = this.r;
                if (radialProgress2 != null && (i = this.W) >= 0) {
                    radialProgress2.d = nwb.w0(i, iwbVar);
                }
                if (this.a0 && (getBackground() instanceof po9)) {
                    ((po9) getBackground()).a(nwb.w0(nwb.d6, iwbVar));
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override // vm9
    public final void e(int i) {
        int M = bm.M(16.0f);
        if (this.N) {
            i = 0;
        }
        int i2 = M + i;
        this.L = i2;
        if (this.M) {
            i2 += bm.M(21.0f);
        }
        this.K = i2;
        int M2 = this.M ? bm.M(31.0f) : this.I;
        int i3 = this.K;
        int i4 = this.J;
        this.E.p(i3, M2, i3 + i4, i4 + M2);
        requestLayout();
    }

    public final void g(TLRPC.Document document) {
        String str;
        i67 i67Var;
        vl0 vl0Var = this.a;
        String str2 = (vl0Var == null || (i67Var = vl0Var.g) == null) ? null : i67Var.e;
        File file = TextUtils.isEmpty(str2) ? null : new File(str2);
        String lowerCase = (document == null || (str = document.mime_type) == null) ? "" : str.toLowerCase();
        boolean z = k() && file != null && file.exists() && (lowerCase.startsWith("image/") || lowerCase.equals("video/mp4"));
        boolean X2 = pa7.X2(document);
        this.M = z || X2;
        int M = bm.M(16.0f) + (this.N ? 0 : this.c);
        this.L = M;
        if (this.M) {
            M += bm.M(21.0f);
        }
        this.K = M;
        int M2 = this.M ? bm.M(31.0f) : this.I;
        int i = this.K;
        int i2 = this.J;
        this.E.p(i, M2, i + i2, i2 + M2);
        ImageReceiver imageReceiver = this.F;
        if (z) {
            imageReceiver.i0(this.L, bm.M(10.0f), bm.M(86.0f), bm.M(86.0f));
            imageReceiver.d0(ws5.g(str2), "86_86", null, null, document, 1);
            return;
        }
        if (!X2) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = hf4.x(document.thumbs, dv7.q5, false, null, true);
        eq9 eq9Var = this.T;
        pa7 pa7Var = eq9Var == null ? null : eq9Var.a.r3;
        imageReceiver.i0(this.L, bm.M(10.0f), bm.M(86.0f), bm.M(86.0f));
        ws5 c = x != null ? ws5.c(x, document) : null;
        BitmapDrawable i3 = vs5.i(document.thumbs);
        if (pa7Var == null) {
            pa7Var = this.U;
        }
        imageReceiver.d0(c, "86_86", i3, null, pa7Var, 1);
    }

    @Override // fn9
    public yn9 getCaptionEditText() {
        return this.G.a;
    }

    @Override // us3
    public int getObserverTag() {
        return this.H;
    }

    @Override // fn9
    public vl0 getRow() {
        return this.a;
    }

    @Override // us3
    public final void h(long j, long j2) {
        this.E.o(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
    }

    public final TLRPC.Document i() {
        i67 i67Var;
        vl0 vl0Var = this.a;
        if (vl0Var == null || (i67Var = vl0Var.g) == null) {
            return null;
        }
        return i67Var.h;
    }

    @Override // oub
    public final void j(ArrayList arrayList) {
        this.G.e(arrayList);
    }

    public final boolean k() {
        i67 i67Var;
        vl0 vl0Var = this.a;
        return (vl0Var == null || (i67Var = vl0Var.g) == null || !i67Var.a()) ? false : true;
    }

    public final void l() {
        int i;
        float f;
        i67 i67Var;
        TLRPC.Document i2 = i();
        if (i2 == null) {
            return;
        }
        if (this.M) {
            i = this.L;
            f = 97.0f;
        } else {
            i = this.K;
            f = 54.0f;
        }
        int max = Math.max(bm.M(40.0f), (((getMeasuredWidth() > 0 ? getMeasuredWidth() : bm.q.x) - (bm.M(f) + i)) - bm.M(16.0f)) - (this.N ? this.c : 0));
        float M = bm.M(15.0f);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(M);
        textPaint.setTypeface(bm.o());
        float M2 = bm.M(13.0f);
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(M2);
        String C = hf4.C(i2);
        if (TextUtils.isEmpty(C) && (i67Var = this.a.g) != null && !TextUtils.isEmpty(i67Var.e)) {
            C = new File(this.a.g.e).getName();
        }
        if (C == null) {
            C = "";
        }
        CharSequence ellipsize = TextUtils.ellipsize(C, textPaint, max, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.R = new StaticLayout(ellipsize, textPaint, max, alignment, 1.0f, 0.0f, false);
        long j = i2.size;
        if (j <= 0) {
            i67 i67Var2 = this.a.g;
            j = (i67Var2 == null || TextUtils.isEmpty(i67Var2.e)) ? 0L : new File(this.a.g.e).length();
        }
        this.S = new StaticLayout(bm.j0(j, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007a, code lost:
    
        if (r6.exists() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(boolean z) {
        File L;
        i67 i67Var;
        boolean z2 = this.M;
        iwb iwbVar = this.r;
        RadialProgress2 radialProgress2 = this.E;
        if (z2) {
            radialProgress2.g(nwb.cf, nwb.df, nwb.ef, nwb.ff);
            int i = nwb.Yd;
            this.W = i;
            radialProgress2.d = nwb.w0(i, iwbVar);
        } else {
            radialProgress2.g(nwb.Ze, nwb.af, nwb.ld, nwb.md);
            int i2 = nwb.se;
            this.W = i2;
            radialProgress2.d = nwb.w0(i2, iwbVar);
        }
        boolean k = k();
        int i3 = this.n;
        if (k) {
            ws3.q(i3).v(this);
            radialProgress2.o(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            return;
        }
        String s = hf4.s(null, i());
        vl0 vl0Var = this.a;
        if (vl0Var != null && (i67Var = vl0Var.g) != null && !TextUtils.isEmpty(i67Var.e)) {
            L = new File(this.a.g.e);
        }
        if (i() == null) {
            L = null;
        } else {
            hf4.H(i3);
            L = hf4.L(i(), null, false, true);
            if (L == null || !L.exists()) {
                hf4.H(i3);
                L = hf4.L(i(), null, true, true);
            }
        }
        if (L != null && L.exists()) {
            ws3.q(i3).v(this);
            this.Q = (byte) 0;
            radialProgress2.setIcon(this.M ? 4 : 5, false, z);
        } else {
            if (TextUtils.isEmpty(s)) {
                return;
            }
            ws3.q(i3).a(s, null, this);
            if (!hf4.H(i3).U(s)) {
                this.Q = (byte) 1;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            } else {
                this.Q = (byte) 2;
                Float s2 = vs5.z().s(s);
                radialProgress2.o(z, s2 != null ? s2.floatValue() : 0.0f);
                radialProgress2.setIcon(3, true, z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.O = true;
        this.E.m(this);
        this.F.I();
        n(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.O = false;
        this.F.K();
        ws3.q(this.n).v(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        pub textSelectionHelper;
        if (i() != null) {
            boolean z = this.M;
            iwb iwbVar = this.r;
            if (z && !this.F.h(canvas, null)) {
                int w0 = nwb.w0(nwb.xe, iwbVar);
                Paint paint = this.w;
                paint.setColor(w0);
                canvas.drawRoundRect(this.L, bm.M(10.0f), bm.M(86.0f) + this.L, bm.M(96.0f), bm.M(6.0f), bm.M(6.0f), paint);
            }
            this.E.draw(canvas);
            if (this.M) {
                i = this.L;
                f = 97.0f;
            } else {
                i = this.K;
                f = 54.0f;
            }
            int M = bm.M(f) + i;
            this.x.setColor(nwb.w0(nwb.ue, iwbVar));
            int M2 = bm.M(12.0f);
            if (this.R != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.R.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(nwb.w0(nwb.ee, iwbVar));
            StaticLayout staticLayout = this.R;
            int M3 = bm.M(2.0f) + M2 + (staticLayout == null ? 0 : staticLayout.getHeight());
            if (this.S != null) {
                canvas.save();
                canvas.translate(M, M3);
                this.S.draw(canvas);
                canvas.restore();
            }
            if (this.T == null || !(getParent() instanceof RecyclerView) || (textSelectionHelper = this.T.a.getTextSelectionHelper()) == null || !textSelectionHelper.w()) {
                return;
            }
            ((RecyclerView) getParent()).getClass();
            int S = RecyclerView.S(this);
            if (S <= textSelectionHelper.p0 || S > textSelectionHelper.s0) {
                return;
            }
            canvas.drawRoundRect(bm.M(8.0f) + (this.N ? 0 : this.c), bm.M(2.0f), (getWidth() - (this.N ? this.c : 0)) - bm.M(8.0f), bm.M(this.M ? 104.0f : 64.0f), bm.M(8.0f), bm.M(8.0f), this.s);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2 = this.N;
        int i5 = this.c;
        int i6 = 0;
        if (!z2) {
            i6 = i5;
            i5 = 0;
        }
        this.G.g(i6, i5, i3 - i, bm.M(this.M ? 106.0f : 66.0f));
        l();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        boolean z = this.N;
        int i3 = this.c;
        int i4 = 0;
        if (!z) {
            i4 = i3;
            i3 = 0;
        }
        setMeasuredDimension(size, bm.M(this.M ? 106.0f : 66.0f) + this.G.h(i4, i3, size));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Object[] objArr;
        pa7 pa7Var;
        if (motionEvent.getX() >= this.L && motionEvent.getX() <= getWidth() - bm.M(12.0f) && motionEvent.getY() >= bm.M(10.0f)) {
            if (motionEvent.getY() <= bm.M(this.M ? 96.0f : 54.0f)) {
                objArr = true;
                if (motionEvent.getActionMasked() != 0 && objArr == true) {
                    this.P = true;
                    return true;
                }
                if (motionEvent.getActionMasked() == 1 || !this.P) {
                    if (motionEvent.getActionMasked() == 3) {
                        this.P = false;
                    }
                    if (this.P && !super.onTouchEvent(motionEvent)) {
                        return false;
                    }
                } else {
                    this.P = false;
                    if (objArr != false) {
                        playSoundEffect(0);
                        if (k()) {
                            eq9 eq9Var = this.T;
                            if (eq9Var != null) {
                                vl0 vl0Var = this.a;
                                jq9 jq9Var = eq9Var.a;
                                mr9 mr9Var = (mr9) jq9Var.i4.remove(vl0Var.g);
                                if (mr9Var != null) {
                                    mr9Var.b();
                                }
                                wo9 wo9Var = jq9Var.S3;
                                if (wo9Var != null) {
                                    wo9Var.d();
                                }
                                jq9Var.u3.remove(vl0Var);
                                jq9Var.h3.O(true);
                                wo9 wo9Var2 = jq9Var.S3;
                                if (wo9Var2 != null) {
                                    wo9Var2.h();
                                }
                                jq9Var.q3.onContentChanged();
                            }
                        } else {
                            byte b = this.Q;
                            Activity activity = null;
                            if (b == 0) {
                                Context context = getContext();
                                while (true) {
                                    if (context instanceof ContextWrapper) {
                                        if (context instanceof Activity) {
                                            activity = (Activity) context;
                                            break;
                                        }
                                        context = ((ContextWrapper) context).getBaseContext();
                                    } else if (context instanceof Activity) {
                                        activity = (Activity) context;
                                    }
                                }
                                if (activity != null && (pa7Var = this.U) != null) {
                                    bm.u2(pa7Var, activity, this.r, false);
                                }
                            } else {
                                RadialProgress2 radialProgress2 = this.E;
                                int i = this.n;
                                if (b == 1 && i() != null) {
                                    eq9 eq9Var2 = this.T;
                                    pa7 pa7Var2 = eq9Var2 != null ? eq9Var2.a.r3 : null;
                                    hf4 H = hf4.H(i);
                                    TLRPC.Document i2 = i();
                                    if (pa7Var2 == null) {
                                        pa7Var2 = this.U;
                                    }
                                    H.Z(i2, pa7Var2, 1, 1);
                                    this.Q = (byte) 2;
                                    radialProgress2.setIcon(3, true, true);
                                } else if (this.Q == 2 && i() != null) {
                                    hf4.H(i).g(i());
                                    this.Q = (byte) 1;
                                    radialProgress2.setIcon(2, false, true);
                                }
                            }
                        }
                        invalidate();
                        return true;
                    }
                }
                return true;
            }
        }
        objArr = false;
        if (motionEvent.getActionMasked() != 0) {
        }
        if (motionEvent.getActionMasked() == 1) {
        }
        if (motionEvent.getActionMasked() == 3) {
        }
        if (this.P) {
        }
        return true;
    }

    @Override // fwb
    public final void updateColors() {
        this.s.setColor(nwb.w0(nwb.lg, this.r));
        en9 en9Var = this.G;
        if (en9Var != null) {
            en9Var.a();
        }
    }

    @Override // us3
    public final void m(long j, long j2) {
    }
}
