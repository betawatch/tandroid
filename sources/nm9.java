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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class nm9 extends ql9 implements evb, ltb, am9, ms3 {
    public final RadialProgress2 E;
    public final ImageReceiver F;
    public final zl9 G;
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
    public yo9 T;
    public e97 U;
    public TLRPC.Document V;
    public int W;
    public boolean a0;
    public int b0;
    public final int n;
    public final hvb r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public nm9(int i, hvb hvbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = pl.M(10.0f);
        this.I = M;
        int M2 = pl.M(44.0f);
        this.J = M2;
        this.K = pl.M(16.0f);
        this.L = pl.M(16.0f);
        this.W = -1;
        this.b0 = jwb.b;
        this.n = i;
        this.r = hvbVar;
        setWillNotDraw(false);
        setMinimumHeight(pl.M(66.0f));
        this.H = os3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, hvbVar);
        this.E = radialProgress2;
        radialProgress2.setCircleRadius(pl.M(24.0f));
        int i2 = this.K;
        radialProgress2.p(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.F = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.q0(pl.M(6.0f));
        zl9 zl9Var = new zl9(context, hvbVar, new ct8(this, (byte) 7));
        this.G = zl9Var;
        addView(zl9Var.a, j0f.e(-2, -2, 51));
        updateColors();
    }

    @Override // ms3
    public final void C(boolean z) {
        n(true);
    }

    @Override // ms3
    public final void O(String str) {
        this.E.o(true, 1.0f);
        n(true);
    }

    @Override // am9
    public final boolean a(int i, int i2) {
        return this.G.f(i, i2);
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.lg));
    }

    @Override // am9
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
        int i3 = jwb.b;
        if (i2 != i3) {
            this.b0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.E;
                hvb hvbVar = this.r;
                if (radialProgress2 != null && (i = this.W) >= 0) {
                    radialProgress2.d = lvb.v0(i, hvbVar);
                }
                if (this.a0 && (getBackground() instanceof kn9)) {
                    ((kn9) getBackground()).a(lvb.v0(lvb.d6, hvbVar));
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override // ql9
    public final void e(int i) {
        int M = pl.M(16.0f);
        if (this.N) {
            i = 0;
        }
        int i2 = M + i;
        this.L = i2;
        if (this.M) {
            i2 += pl.M(21.0f);
        }
        this.K = i2;
        int M2 = this.M ? pl.M(31.0f) : this.I;
        int i3 = this.K;
        int i4 = this.J;
        this.E.p(i3, M2, i3 + i4, i4 + M2);
        requestLayout();
    }

    public final void g(TLRPC.Document document) {
        String str;
        y47 y47Var;
        kl0 kl0Var = this.a;
        String str2 = (kl0Var == null || (y47Var = kl0Var.g) == null) ? null : y47Var.e;
        File file = TextUtils.isEmpty(str2) ? null : new File(str2);
        String lowerCase = (document == null || (str = document.mime_type) == null) ? "" : str.toLowerCase();
        boolean z = j() && file != null && file.exists() && (lowerCase.startsWith("image/") || lowerCase.equals("video/mp4"));
        boolean X2 = e97.X2(document);
        this.M = z || X2;
        int M = pl.M(16.0f) + (this.N ? 0 : this.c);
        this.L = M;
        if (this.M) {
            M += pl.M(21.0f);
        }
        this.K = M;
        int M2 = this.M ? pl.M(31.0f) : this.I;
        int i = this.K;
        int i2 = this.J;
        this.E.p(i, M2, i + i2, i2 + M2);
        ImageReceiver imageReceiver = this.F;
        if (z) {
            imageReceiver.i0(this.L, pl.M(10.0f), pl.M(86.0f), pl.M(86.0f));
            imageReceiver.d0(lr5.g(str2), "86_86", null, null, document, 1);
            return;
        }
        if (!X2) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = ze4.x(document.thumbs, rt7.q5, false, null, true);
        yo9 yo9Var = this.T;
        e97 e97Var = yo9Var == null ? null : yo9Var.a.q3;
        imageReceiver.i0(this.L, pl.M(10.0f), pl.M(86.0f), pl.M(86.0f));
        lr5 c = x != null ? lr5.c(x, document) : null;
        BitmapDrawable i3 = kr5.i(document.thumbs);
        if (e97Var == null) {
            e97Var = this.U;
        }
        imageReceiver.d0(c, "86_86", i3, null, e97Var, 1);
    }

    @Override // am9
    public tm9 getCaptionEditText() {
        return this.G.a;
    }

    @Override // ms3
    public int getObserverTag() {
        return this.H;
    }

    @Override // am9
    public kl0 getRow() {
        return this.a;
    }

    public final TLRPC.Document h() {
        y47 y47Var;
        kl0 kl0Var = this.a;
        if (kl0Var == null || (y47Var = kl0Var.g) == null) {
            return null;
        }
        return y47Var.h;
    }

    @Override // ms3
    public final void i(long j, long j2) {
        this.E.o(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
    }

    public final boolean j() {
        y47 y47Var;
        kl0 kl0Var = this.a;
        return (kl0Var == null || (y47Var = kl0Var.g) == null || !y47Var.a()) ? false : true;
    }

    @Override // ltb
    public final void k(ArrayList arrayList) {
        this.G.e(arrayList);
    }

    public final void l() {
        int i;
        float f;
        y47 y47Var;
        TLRPC.Document h = h();
        if (h == null) {
            return;
        }
        if (this.M) {
            i = this.L;
            f = 97.0f;
        } else {
            i = this.K;
            f = 54.0f;
        }
        int max = Math.max(pl.M(40.0f), (((getMeasuredWidth() > 0 ? getMeasuredWidth() : pl.q.x) - (pl.M(f) + i)) - pl.M(16.0f)) - (this.N ? this.c : 0));
        float M = pl.M(15.0f);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(M);
        textPaint.setTypeface(pl.o());
        float M2 = pl.M(13.0f);
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(M2);
        String C = ze4.C(h);
        if (TextUtils.isEmpty(C) && (y47Var = this.a.g) != null && !TextUtils.isEmpty(y47Var.e)) {
            C = new File(this.a.g.e).getName();
        }
        if (C == null) {
            C = "";
        }
        CharSequence ellipsize = TextUtils.ellipsize(C, textPaint, max, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.R = new StaticLayout(ellipsize, textPaint, max, alignment, 1.0f, 0.0f, false);
        long j = h.size;
        if (j <= 0) {
            y47 y47Var2 = this.a.g;
            j = (y47Var2 == null || TextUtils.isEmpty(y47Var2.e)) ? 0L : new File(this.a.g.e).length();
        }
        this.S = new StaticLayout(pl.j0(j, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007a, code lost:
    
        if (r6.exists() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(boolean z) {
        File L;
        y47 y47Var;
        boolean z2 = this.M;
        hvb hvbVar = this.r;
        RadialProgress2 radialProgress2 = this.E;
        if (z2) {
            radialProgress2.g(lvb.cf, lvb.df, lvb.ef, lvb.ff);
            int i = lvb.Yd;
            this.W = i;
            radialProgress2.d = lvb.v0(i, hvbVar);
        } else {
            radialProgress2.g(lvb.Ze, lvb.af, lvb.ld, lvb.md);
            int i2 = lvb.se;
            this.W = i2;
            radialProgress2.d = lvb.v0(i2, hvbVar);
        }
        boolean j = j();
        int i3 = this.n;
        if (j) {
            os3.q(i3).v(this);
            radialProgress2.o(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            return;
        }
        String s = ze4.s(null, h());
        kl0 kl0Var = this.a;
        if (kl0Var != null && (y47Var = kl0Var.g) != null && !TextUtils.isEmpty(y47Var.e)) {
            L = new File(this.a.g.e);
        }
        if (h() == null) {
            L = null;
        } else {
            ze4.H(i3);
            L = ze4.L(h(), null, false, true);
            if (L == null || !L.exists()) {
                ze4.H(i3);
                L = ze4.L(h(), null, true, true);
            }
        }
        if (L != null && L.exists()) {
            os3.q(i3).v(this);
            this.Q = (byte) 0;
            radialProgress2.setIcon(this.M ? 4 : 5, false, z);
        } else {
            if (TextUtils.isEmpty(s)) {
                return;
            }
            os3.q(i3).a(s, null, this);
            if (!ze4.H(i3).U(s)) {
                this.Q = (byte) 1;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            } else {
                this.Q = (byte) 2;
                Float s2 = kr5.z().s(s);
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
        os3.q(this.n).v(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        mtb textSelectionHelper;
        if (h() != null) {
            boolean z = this.M;
            hvb hvbVar = this.r;
            if (z && !this.F.h(canvas, null)) {
                int v0 = lvb.v0(lvb.xe, hvbVar);
                Paint paint = this.w;
                paint.setColor(v0);
                canvas.drawRoundRect(this.L, pl.M(10.0f), pl.M(86.0f) + this.L, pl.M(96.0f), pl.M(6.0f), pl.M(6.0f), paint);
            }
            this.E.draw(canvas);
            if (this.M) {
                i = this.L;
                f = 97.0f;
            } else {
                i = this.K;
                f = 54.0f;
            }
            int M = pl.M(f) + i;
            this.x.setColor(lvb.v0(lvb.ue, hvbVar));
            int M2 = pl.M(12.0f);
            if (this.R != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.R.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(lvb.v0(lvb.ee, hvbVar));
            StaticLayout staticLayout = this.R;
            int M3 = pl.M(2.0f) + M2 + (staticLayout == null ? 0 : staticLayout.getHeight());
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
            canvas.drawRoundRect(pl.M(8.0f) + (this.N ? 0 : this.c), pl.M(2.0f), (getWidth() - (this.N ? this.c : 0)) - pl.M(8.0f), pl.M(this.M ? 104.0f : 64.0f), pl.M(8.0f), pl.M(8.0f), this.s);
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
        this.G.g(i6, i5, i3 - i, pl.M(this.M ? 106.0f : 66.0f));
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
        setMeasuredDimension(size, pl.M(this.M ? 106.0f : 66.0f) + this.G.h(i4, i3, size));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Object[] objArr;
        e97 e97Var;
        if (motionEvent.getX() >= this.L && motionEvent.getX() <= getWidth() - pl.M(12.0f) && motionEvent.getY() >= pl.M(10.0f)) {
            if (motionEvent.getY() <= pl.M(this.M ? 96.0f : 54.0f)) {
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
                        if (j()) {
                            yo9 yo9Var = this.T;
                            if (yo9Var != null) {
                                kl0 kl0Var = this.a;
                                dp9 dp9Var = yo9Var.a;
                                gq9 gq9Var = (gq9) dp9Var.h4.remove(kl0Var.g);
                                if (gq9Var != null) {
                                    gq9Var.b();
                                }
                                rn9 rn9Var = dp9Var.R3;
                                if (rn9Var != null) {
                                    rn9Var.d();
                                }
                                dp9Var.t3.remove(kl0Var);
                                dp9Var.g3.O(true);
                                rn9 rn9Var2 = dp9Var.R3;
                                if (rn9Var2 != null) {
                                    rn9Var2.h();
                                }
                                dp9Var.p3.onContentChanged();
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
                                if (activity != null && (e97Var = this.U) != null) {
                                    pl.t2(e97Var, activity, this.r, false);
                                }
                            } else {
                                RadialProgress2 radialProgress2 = this.E;
                                int i = this.n;
                                if (b == 1 && h() != null) {
                                    yo9 yo9Var2 = this.T;
                                    e97 e97Var2 = yo9Var2 != null ? yo9Var2.a.q3 : null;
                                    ze4 H = ze4.H(i);
                                    TLRPC.Document h = h();
                                    if (e97Var2 == null) {
                                        e97Var2 = this.U;
                                    }
                                    H.Z(h, e97Var2, 1, 1);
                                    this.Q = (byte) 2;
                                    radialProgress2.setIcon(3, true, true);
                                } else if (this.Q == 2 && h() != null) {
                                    ze4.H(i).g(h());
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

    @Override // evb
    public final void updateColors() {
        this.s.setColor(lvb.v0(lvb.lg, this.r));
        zl9 zl9Var = this.G;
        if (zl9Var != null) {
            zl9Var.a();
        }
    }

    @Override // ms3
    public final void m(long j, long j2) {
    }
}
