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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class bk9 extends gj9 implements tue, zse, qj9, js3 {
    public final RadialProgress2 H;
    public final ImageReceiver I;
    public final gk4 J;
    public final int K;
    public final int L;
    public final int M;
    public int N;
    public int O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public byte T;
    public StaticLayout U;
    public StaticLayout V;
    public jm9 W;
    public z77 a0;
    public TLRPC.Document b0;
    public int c0;
    public boolean d0;
    public int e0;
    public final int n;
    public final wue r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public bk9(int i, wue wueVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = pm.M(10.0f);
        this.L = M;
        int M2 = pm.M(44.0f);
        this.M = M2;
        this.N = pm.M(16.0f);
        this.O = pm.M(16.0f);
        this.c0 = -1;
        this.e0 = bwe.b;
        this.n = i;
        this.r = wueVar;
        setWillNotDraw(false);
        setMinimumHeight(pm.M(66.0f));
        this.K = ls3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, wueVar);
        this.H = radialProgress2;
        radialProgress2.setCircleRadius(pm.M(24.0f));
        int i2 = this.N;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.o0(pm.M(6.0f));
        gk4 gk4Var = new gk4(context, wueVar, new g88(this, (byte) 15));
        this.J = gk4Var;
        addView((gk9) gk4Var.c, g2i.e(-2, -2, 51));
        updateColors();
    }

    @Override // js3
    public final void G(boolean z) {
        n(true);
    }

    @Override // js3
    public final void S(String str) {
        this.H.n(true, 1.0f);
        n(true);
    }

    @Override // qj9
    public final boolean a(int i, int i2) {
        return this.J.E(i, i2);
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.fg));
    }

    @Override // qj9
    public final void b() {
        this.J.L();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.J.n(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        int i2 = this.e0;
        int i3 = bwe.b;
        if (i2 != i3) {
            this.e0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.H;
                wue wueVar = this.r;
                if (radialProgress2 != null && (i = this.c0) >= 0) {
                    radialProgress2.d = ave.u0(i, wueVar);
                }
                if (this.d0 && (getBackground() instanceof wk9)) {
                    ((wk9) getBackground()).a(ave.u0(ave.X5, wueVar));
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override // gj9
    public final void e(int i) {
        int M = pm.M(16.0f);
        if (this.Q) {
            i = 0;
        }
        int i2 = M + i;
        this.O = i2;
        if (this.P) {
            i2 += pm.M(21.0f);
        }
        this.N = i2;
        int M2 = this.P ? pm.M(31.0f) : this.L;
        int i3 = this.N;
        int i4 = this.M;
        this.H.o(i3, M2, i3 + i4, i4 + M2);
        requestLayout();
    }

    @Override // zse
    public final void f(ArrayList arrayList) {
        this.J.s(arrayList);
    }

    @Override // qj9
    public gk9 getCaptionEditText() {
        return (gk9) this.J.c;
    }

    @Override // js3
    public int getObserverTag() {
        return this.K;
    }

    @Override // qj9
    public hm0 getRow() {
        return this.a;
    }

    public final void h(TLRPC.Document document) {
        String str;
        f47 f47Var;
        hm0 hm0Var = this.a;
        String str2 = (hm0Var == null || (f47Var = hm0Var.g) == null) ? null : f47Var.e;
        File file = TextUtils.isEmpty(str2) ? null : new File(str2);
        String lowerCase = (document == null || (str = document.mime_type) == null) ? "" : str.toLowerCase();
        boolean z = k() && file != null && file.exists() && (lowerCase.startsWith("image/") || lowerCase.equals("video/mp4"));
        boolean k3 = z77.k3(document);
        this.P = z || k3;
        int M = pm.M(16.0f) + (this.Q ? 0 : this.c);
        this.O = M;
        if (this.P) {
            M += pm.M(21.0f);
        }
        this.N = M;
        int M2 = this.P ? pm.M(31.0f) : this.L;
        int i = this.N;
        int i2 = this.M;
        this.H.o(i, M2, i + i2, i2 + M2);
        ImageReceiver imageReceiver = this.I;
        if (z) {
            imageReceiver.g0(this.O, pm.M(10.0f), pm.M(86.0f), pm.M(86.0f));
            imageReceiver.b0(tq5.g(str2), "86_86", null, null, document, 1);
            return;
        }
        if (!k3) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize y = le4.y(document.thumbs, ws7.q5, false, null, true);
        jm9 jm9Var = this.W;
        z77 z77Var = jm9Var == null ? null : jm9Var.a.t3;
        imageReceiver.g0(this.O, pm.M(10.0f), pm.M(86.0f), pm.M(86.0f));
        tq5 d = y != null ? tq5.d(y, document) : null;
        BitmapDrawable i3 = sq5.i(document.thumbs);
        if (z77Var == null) {
            z77Var = this.a0;
        }
        imageReceiver.b0(d, "86_86", i3, null, z77Var, 1);
    }

    @Override // js3
    public final void i(long j, long j2) {
        this.H.n(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
    }

    public final TLRPC.Document j() {
        f47 f47Var;
        hm0 hm0Var = this.a;
        if (hm0Var == null || (f47Var = hm0Var.g) == null) {
            return null;
        }
        return f47Var.h;
    }

    public final boolean k() {
        f47 f47Var;
        hm0 hm0Var = this.a;
        return (hm0Var == null || (f47Var = hm0Var.g) == null || !f47Var.a()) ? false : true;
    }

    public final void l() {
        int i;
        float f;
        f47 f47Var;
        TLRPC.Document j = j();
        if (j == null) {
            return;
        }
        if (this.P) {
            i = this.O;
            f = 97.0f;
        } else {
            i = this.N;
            f = 54.0f;
        }
        int max = Math.max(pm.M(40.0f), (((getMeasuredWidth() > 0 ? getMeasuredWidth() : pm.q.x) - (pm.M(f) + i)) - pm.M(16.0f)) - (this.Q ? this.c : 0));
        float M = pm.M(15.0f);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(M);
        textPaint.setTypeface(pm.o());
        float M2 = pm.M(13.0f);
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(M2);
        String D = le4.D(j);
        if (TextUtils.isEmpty(D) && (f47Var = this.a.g) != null && !TextUtils.isEmpty(f47Var.e)) {
            D = new File(this.a.g.e).getName();
        }
        if (D == null) {
            D = "";
        }
        CharSequence ellipsize = TextUtils.ellipsize(D, textPaint, max, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.U = new StaticLayout(ellipsize, textPaint, max, alignment, 1.0f, 0.0f, false);
        long j2 = j.size;
        if (j2 <= 0) {
            f47 f47Var2 = this.a.g;
            j2 = (f47Var2 == null || TextUtils.isEmpty(f47Var2.e)) ? 0L : new File(this.a.g.e).length();
        }
        this.V = new StaticLayout(pm.j0(j2, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007a, code lost:
    
        if (r6.exists() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(boolean z) {
        File M;
        f47 f47Var;
        boolean z2 = this.P;
        wue wueVar = this.r;
        RadialProgress2 radialProgress2 = this.H;
        if (z2) {
            radialProgress2.f(ave.We, ave.Xe, ave.Ye, ave.Ze);
            int i = ave.Sd;
            this.c0 = i;
            radialProgress2.d = ave.u0(i, wueVar);
        } else {
            radialProgress2.f(ave.Te, ave.Ue, ave.fd, ave.gd);
            int i2 = ave.me;
            this.c0 = i2;
            radialProgress2.d = ave.u0(i2, wueVar);
        }
        boolean k = k();
        int i3 = this.n;
        if (k) {
            ls3.q(i3).v(this);
            radialProgress2.n(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            return;
        }
        String t = le4.t(null, j());
        hm0 hm0Var = this.a;
        if (hm0Var != null && (f47Var = hm0Var.g) != null && !TextUtils.isEmpty(f47Var.e)) {
            M = new File(this.a.g.e);
        }
        if (j() == null) {
            M = null;
        } else {
            le4.I(i3);
            M = le4.M(j(), null, false, true);
            if (M == null || !M.exists()) {
                le4.I(i3);
                M = le4.M(j(), null, true, true);
            }
        }
        if (M != null && M.exists()) {
            ls3.q(i3).v(this);
            this.T = (byte) 0;
            radialProgress2.setIcon(this.P ? 4 : 5, false, z);
        } else {
            if (TextUtils.isEmpty(t)) {
                return;
            }
            ls3.q(i3).a(t, null, this);
            if (!le4.I(i3).V(t)) {
                this.T = (byte) 1;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            } else {
                this.T = (byte) 2;
                Float s = sq5.z().s(t);
                radialProgress2.n(z, s != null ? s.floatValue() : 0.0f);
                radialProgress2.setIcon(3, true, z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.R = true;
        this.H.l(this);
        this.I.H();
        n(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.R = false;
        this.I.J();
        ls3.q(this.n).v(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        ate textSelectionHelper;
        if (j() != null) {
            boolean z = this.P;
            wue wueVar = this.r;
            if (z && !this.I.g(canvas)) {
                int u0 = ave.u0(ave.re, wueVar);
                Paint paint = this.w;
                paint.setColor(u0);
                canvas.drawRoundRect(this.O, pm.M(10.0f), pm.M(86.0f) + this.O, pm.M(96.0f), pm.M(6.0f), pm.M(6.0f), paint);
            }
            this.H.draw(canvas);
            if (this.P) {
                i = this.O;
                f = 97.0f;
            } else {
                i = this.N;
                f = 54.0f;
            }
            int M = pm.M(f) + i;
            this.x.setColor(ave.u0(ave.oe, wueVar));
            int M2 = pm.M(12.0f);
            if (this.U != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.U.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(ave.u0(ave.Yd, wueVar));
            StaticLayout staticLayout = this.U;
            int M3 = pm.M(2.0f) + M2 + (staticLayout == null ? 0 : staticLayout.getHeight());
            if (this.V != null) {
                canvas.save();
                canvas.translate(M, M3);
                this.V.draw(canvas);
                canvas.restore();
            }
            if (this.W == null || !(getParent() instanceof RecyclerView) || (textSelectionHelper = this.W.a.getTextSelectionHelper()) == null || !textSelectionHelper.w()) {
                return;
            }
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U <= textSelectionHelper.p0 || U > textSelectionHelper.s0) {
                return;
            }
            canvas.drawRoundRect(pm.M(8.0f) + (this.Q ? 0 : this.c), pm.M(2.0f), (getWidth() - (this.Q ? this.c : 0)) - pm.M(8.0f), pm.M(this.P ? 104.0f : 64.0f), pm.M(8.0f), pm.M(8.0f), this.s);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2 = this.Q;
        int i5 = this.c;
        int i6 = 0;
        if (!z2) {
            i6 = i5;
            i5 = 0;
        }
        this.J.F(i6, i5, i3 - i, pm.M(this.P ? 106.0f : 66.0f));
        l();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        boolean z = this.Q;
        int i3 = this.c;
        int i4 = 0;
        if (!z) {
            i4 = i3;
            i3 = 0;
        }
        setMeasuredDimension(size, pm.M(this.P ? 106.0f : 66.0f) + this.J.G(i4, i3, size));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Object[] objArr;
        z77 z77Var;
        if (motionEvent.getX() >= this.O && motionEvent.getX() <= getWidth() - pm.M(12.0f) && motionEvent.getY() >= pm.M(10.0f)) {
            if (motionEvent.getY() <= pm.M(this.P ? 96.0f : 54.0f)) {
                objArr = true;
                if (motionEvent.getActionMasked() != 0 && objArr == true) {
                    this.S = true;
                    return true;
                }
                if (motionEvent.getActionMasked() == 1 || !this.S) {
                    if (motionEvent.getActionMasked() == 3) {
                        this.S = false;
                    }
                    if (this.S && !super.onTouchEvent(motionEvent)) {
                        return false;
                    }
                } else {
                    this.S = false;
                    if (objArr != false) {
                        playSoundEffect(0);
                        if (k()) {
                            jm9 jm9Var = this.W;
                            if (jm9Var != null) {
                                hm0 hm0Var = this.a;
                                om9 om9Var = jm9Var.a;
                                rn9 rn9Var = (rn9) om9Var.k4.remove(hm0Var.g);
                                if (rn9Var != null) {
                                    rn9Var.b();
                                }
                                dl9 dl9Var = om9Var.U3;
                                if (dl9Var != null) {
                                    dl9Var.d();
                                }
                                om9Var.w3.remove(hm0Var);
                                om9Var.j3.O(true);
                                dl9 dl9Var2 = om9Var.U3;
                                if (dl9Var2 != null) {
                                    dl9Var2.h();
                                }
                                om9Var.s3.onContentChanged();
                            }
                        } else {
                            byte b = this.T;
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
                                if (activity != null && (z77Var = this.a0) != null) {
                                    pm.v2(z77Var, activity, this.r, false);
                                }
                            } else {
                                RadialProgress2 radialProgress2 = this.H;
                                int i = this.n;
                                if (b == 1 && j() != null) {
                                    jm9 jm9Var2 = this.W;
                                    z77 z77Var2 = jm9Var2 != null ? jm9Var2.a.t3 : null;
                                    le4 I = le4.I(i);
                                    TLRPC.Document j = j();
                                    if (z77Var2 == null) {
                                        z77Var2 = this.a0;
                                    }
                                    I.a0(j, z77Var2, 1, 1);
                                    this.T = (byte) 2;
                                    radialProgress2.setIcon(3, true, true);
                                } else if (this.T == 2 && j() != null) {
                                    le4.I(i).g(j());
                                    this.T = (byte) 1;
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
        if (this.S) {
        }
        return true;
    }

    @Override // tue
    public final void updateColors() {
        this.s.setColor(ave.u0(ave.fg, this.r));
        gk4 gk4Var = this.J;
        if (gk4Var != null) {
            gk4Var.d();
        }
    }

    @Override // js3
    public final void m(long j, long j2) {
    }
}
