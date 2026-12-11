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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jn9 extends mm9 implements bwb, kub, wm9, ss3 {
    public final RadialProgress2 E;
    public final ImageReceiver F;
    public final vm9 G;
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
    public xp9 T;
    public ca7 U;
    public TLRPC.Document V;
    public int W;
    public boolean a0;
    public int b0;
    public final int n;
    public final ewb r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public jn9(int i, ewb ewbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = am.M(10.0f);
        this.I = M;
        int M2 = am.M(44.0f);
        this.J = M2;
        this.K = am.M(16.0f);
        this.L = am.M(16.0f);
        this.W = -1;
        this.b0 = hxb.b;
        this.n = i;
        this.r = ewbVar;
        setWillNotDraw(false);
        setMinimumHeight(am.M(66.0f));
        this.H = us3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, ewbVar);
        this.E = radialProgress2;
        radialProgress2.setCircleRadius(am.M(24.0f));
        int i2 = this.K;
        radialProgress2.p(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.F = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.q0(am.M(6.0f));
        vm9 vm9Var = new vm9(context, ewbVar, new fu8(this, (byte) 7));
        this.G = vm9Var;
        addView(vm9Var.a, b1f.e(-2, -2, 51));
        updateColors();
    }

    @Override // ss3
    public final void C(boolean z) {
        n(true);
    }

    @Override // ss3
    public final void O(String str) {
        this.E.o(true, 1.0f);
        n(true);
    }

    @Override // wm9
    public final boolean a(int i, int i2) {
        return this.G.f(i, i2);
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.lg));
    }

    @Override // wm9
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
        int i3 = hxb.b;
        if (i2 != i3) {
            this.b0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.E;
                ewb ewbVar = this.r;
                if (radialProgress2 != null && (i = this.W) >= 0) {
                    radialProgress2.d = jwb.w0(i, ewbVar);
                }
                if (this.a0 && (getBackground() instanceof ho9)) {
                    ((ho9) getBackground()).a(jwb.w0(jwb.d6, ewbVar));
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override // mm9
    public final void e(int i) {
        int M = am.M(16.0f);
        if (this.N) {
            i = 0;
        }
        int i2 = M + i;
        this.L = i2;
        if (this.M) {
            i2 += am.M(21.0f);
        }
        this.K = i2;
        int M2 = this.M ? am.M(31.0f) : this.I;
        int i3 = this.K;
        int i4 = this.J;
        this.E.p(i3, M2, i3 + i4, i4 + M2);
        requestLayout();
    }

    public final void g(TLRPC.Document document) {
        String str;
        w57 w57Var;
        wl0 wl0Var = this.a;
        String str2 = (wl0Var == null || (w57Var = wl0Var.g) == null) ? null : w57Var.e;
        File file = TextUtils.isEmpty(str2) ? null : new File(str2);
        String lowerCase = (document == null || (str = document.mime_type) == null) ? "" : str.toLowerCase();
        boolean z = k() && file != null && file.exists() && (lowerCase.startsWith("image/") || lowerCase.equals("video/mp4"));
        boolean X2 = ca7.X2(document);
        this.M = z || X2;
        int M = am.M(16.0f) + (this.N ? 0 : this.c);
        this.L = M;
        if (this.M) {
            M += am.M(21.0f);
        }
        this.K = M;
        int M2 = this.M ? am.M(31.0f) : this.I;
        int i = this.K;
        int i2 = this.J;
        this.E.p(i, M2, i + i2, i2 + M2);
        ImageReceiver imageReceiver = this.F;
        if (z) {
            imageReceiver.i0(this.L, am.M(10.0f), am.M(86.0f), am.M(86.0f));
            imageReceiver.d0(vs5.g(str2), "86_86", null, null, document, 1);
            return;
        }
        if (!X2) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = gf4.x(document.thumbs, ru7.q5, false, null, true);
        xp9 xp9Var = this.T;
        ca7 ca7Var = xp9Var == null ? null : xp9Var.a.r3;
        imageReceiver.i0(this.L, am.M(10.0f), am.M(86.0f), am.M(86.0f));
        vs5 c = x != null ? vs5.c(x, document) : null;
        BitmapDrawable i3 = us5.i(document.thumbs);
        if (ca7Var == null) {
            ca7Var = this.U;
        }
        imageReceiver.d0(c, "86_86", i3, null, ca7Var, 1);
    }

    @Override // wm9
    public pn9 getCaptionEditText() {
        return this.G.a;
    }

    @Override // ss3
    public int getObserverTag() {
        return this.H;
    }

    @Override // wm9
    public wl0 getRow() {
        return this.a;
    }

    @Override // ss3
    public final void h(long j, long j2) {
        this.E.o(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
    }

    public final TLRPC.Document i() {
        w57 w57Var;
        wl0 wl0Var = this.a;
        if (wl0Var == null || (w57Var = wl0Var.g) == null) {
            return null;
        }
        return w57Var.h;
    }

    @Override // kub
    public final void j(ArrayList arrayList) {
        this.G.e(arrayList);
    }

    public final boolean k() {
        w57 w57Var;
        wl0 wl0Var = this.a;
        return (wl0Var == null || (w57Var = wl0Var.g) == null || !w57Var.a()) ? false : true;
    }

    public final void l() {
        int i;
        float f;
        w57 w57Var;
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
        int max = Math.max(am.M(40.0f), (((getMeasuredWidth() > 0 ? getMeasuredWidth() : am.q.x) - (am.M(f) + i)) - am.M(16.0f)) - (this.N ? this.c : 0));
        float M = am.M(15.0f);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(M);
        textPaint.setTypeface(am.o());
        float M2 = am.M(13.0f);
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(M2);
        String C = gf4.C(i2);
        if (TextUtils.isEmpty(C) && (w57Var = this.a.g) != null && !TextUtils.isEmpty(w57Var.e)) {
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
            w57 w57Var2 = this.a.g;
            j = (w57Var2 == null || TextUtils.isEmpty(w57Var2.e)) ? 0L : new File(this.a.g.e).length();
        }
        this.S = new StaticLayout(am.j0(j, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007a, code lost:
    
        if (r6.exists() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(boolean z) {
        File L;
        w57 w57Var;
        boolean z2 = this.M;
        ewb ewbVar = this.r;
        RadialProgress2 radialProgress2 = this.E;
        if (z2) {
            radialProgress2.g(jwb.cf, jwb.df, jwb.ef, jwb.ff);
            int i = jwb.Yd;
            this.W = i;
            radialProgress2.d = jwb.w0(i, ewbVar);
        } else {
            radialProgress2.g(jwb.Ze, jwb.af, jwb.ld, jwb.md);
            int i2 = jwb.se;
            this.W = i2;
            radialProgress2.d = jwb.w0(i2, ewbVar);
        }
        boolean k = k();
        int i3 = this.n;
        if (k) {
            us3.q(i3).v(this);
            radialProgress2.o(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            return;
        }
        String s = gf4.s(null, i());
        wl0 wl0Var = this.a;
        if (wl0Var != null && (w57Var = wl0Var.g) != null && !TextUtils.isEmpty(w57Var.e)) {
            L = new File(this.a.g.e);
        }
        if (i() == null) {
            L = null;
        } else {
            gf4.H(i3);
            L = gf4.L(i(), null, false, true);
            if (L == null || !L.exists()) {
                gf4.H(i3);
                L = gf4.L(i(), null, true, true);
            }
        }
        if (L != null && L.exists()) {
            us3.q(i3).v(this);
            this.Q = (byte) 0;
            radialProgress2.setIcon(this.M ? 4 : 5, false, z);
        } else {
            if (TextUtils.isEmpty(s)) {
                return;
            }
            us3.q(i3).a(s, null, this);
            if (!gf4.H(i3).U(s)) {
                this.Q = (byte) 1;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            } else {
                this.Q = (byte) 2;
                Float s2 = us5.z().s(s);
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
        us3.q(this.n).v(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        lub textSelectionHelper;
        if (i() != null) {
            boolean z = this.M;
            ewb ewbVar = this.r;
            if (z && !this.F.h(canvas, null)) {
                int w0 = jwb.w0(jwb.xe, ewbVar);
                Paint paint = this.w;
                paint.setColor(w0);
                canvas.drawRoundRect(this.L, am.M(10.0f), am.M(86.0f) + this.L, am.M(96.0f), am.M(6.0f), am.M(6.0f), paint);
            }
            this.E.draw(canvas);
            if (this.M) {
                i = this.L;
                f = 97.0f;
            } else {
                i = this.K;
                f = 54.0f;
            }
            int M = am.M(f) + i;
            this.x.setColor(jwb.w0(jwb.ue, ewbVar));
            int M2 = am.M(12.0f);
            if (this.R != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.R.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(jwb.w0(jwb.ee, ewbVar));
            StaticLayout staticLayout = this.R;
            int M3 = am.M(2.0f) + M2 + (staticLayout == null ? 0 : staticLayout.getHeight());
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
            canvas.drawRoundRect(am.M(8.0f) + (this.N ? 0 : this.c), am.M(2.0f), (getWidth() - (this.N ? this.c : 0)) - am.M(8.0f), am.M(this.M ? 104.0f : 64.0f), am.M(8.0f), am.M(8.0f), this.s);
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
        this.G.g(i6, i5, i3 - i, am.M(this.M ? 106.0f : 66.0f));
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
        setMeasuredDimension(size, am.M(this.M ? 106.0f : 66.0f) + this.G.h(i4, i3, size));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Object[] objArr;
        ca7 ca7Var;
        if (motionEvent.getX() >= this.L && motionEvent.getX() <= getWidth() - am.M(12.0f) && motionEvent.getY() >= am.M(10.0f)) {
            if (motionEvent.getY() <= am.M(this.M ? 96.0f : 54.0f)) {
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
                            xp9 xp9Var = this.T;
                            if (xp9Var != null) {
                                wl0 wl0Var = this.a;
                                cq9 cq9Var = xp9Var.a;
                                fr9 fr9Var = (fr9) cq9Var.i4.remove(wl0Var.g);
                                if (fr9Var != null) {
                                    fr9Var.b();
                                }
                                oo9 oo9Var = cq9Var.S3;
                                if (oo9Var != null) {
                                    oo9Var.d();
                                }
                                cq9Var.u3.remove(wl0Var);
                                cq9Var.h3.O(true);
                                oo9 oo9Var2 = cq9Var.S3;
                                if (oo9Var2 != null) {
                                    oo9Var2.h();
                                }
                                cq9Var.q3.onContentChanged();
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
                                if (activity != null && (ca7Var = this.U) != null) {
                                    am.u2(ca7Var, activity, this.r, false);
                                }
                            } else {
                                RadialProgress2 radialProgress2 = this.E;
                                int i = this.n;
                                if (b == 1 && i() != null) {
                                    xp9 xp9Var2 = this.T;
                                    ca7 ca7Var2 = xp9Var2 != null ? xp9Var2.a.r3 : null;
                                    gf4 H = gf4.H(i);
                                    TLRPC.Document i2 = i();
                                    if (ca7Var2 == null) {
                                        ca7Var2 = this.U;
                                    }
                                    H.Z(i2, ca7Var2, 1, 1);
                                    this.Q = (byte) 2;
                                    radialProgress2.setIcon(3, true, true);
                                } else if (this.Q == 2 && i() != null) {
                                    gf4.H(i).g(i());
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

    @Override // bwb
    public final void updateColors() {
        this.s.setColor(jwb.w0(jwb.lg, this.r));
        vm9 vm9Var = this.G;
        if (vm9Var != null) {
            vm9Var.a();
        }
    }

    @Override // ss3
    public final void m(long j, long j2) {
    }
}
