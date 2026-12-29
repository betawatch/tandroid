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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class qp9 extends to9 implements rle, xje, dp9, zt3 {
    public final RadialProgress2 H;
    public final ImageReceiver I;
    public final cp9 J;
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
    public as9 W;
    public dc7 a0;
    public TLRPC.Document b0;
    public int c0;
    public boolean d0;
    public int e0;
    public final int n;
    public final ule r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public qp9(int i, ule uleVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = nm.M(10.0f);
        this.L = M;
        int M2 = nm.M(44.0f);
        this.M = M2;
        this.N = nm.M(16.0f);
        this.O = nm.M(16.0f);
        this.c0 = -1;
        this.e0 = ane.b;
        this.n = i;
        this.r = uleVar;
        setWillNotDraw(false);
        setMinimumHeight(nm.M(66.0f));
        this.K = bu3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, uleVar);
        this.H = radialProgress2;
        radialProgress2.setCircleRadius(nm.M(24.0f));
        int i2 = this.N;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.o0(nm.M(6.0f));
        cp9 cp9Var = new cp9(context, uleVar, new hj8(this, (byte) 9));
        this.J = cp9Var;
        addView(cp9Var.a, euh.e(-2, -2, 51));
        updateColors();
    }

    @Override // zt3
    public final void H(boolean z) {
        m(true);
    }

    @Override // zt3
    public final void T(String str) {
        this.H.n(true, 1.0f);
        m(true);
    }

    @Override // dp9
    public final boolean a(int i, int i2) {
        return this.J.f(i, i2);
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.fg));
    }

    @Override // dp9
    public final void b() {
        this.J.i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.J.c(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        int i2 = this.e0;
        int i3 = ane.b;
        if (i2 != i3) {
            this.e0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.H;
                ule uleVar = this.r;
                if (radialProgress2 != null && (i = this.c0) >= 0) {
                    radialProgress2.d = yle.u0(i, uleVar);
                }
                if (this.d0 && (getBackground() instanceof nq9)) {
                    ((nq9) getBackground()).a(yle.u0(yle.X5, uleVar));
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override // to9
    public final void e(int i) {
        int M = nm.M(16.0f);
        if (this.Q) {
            i = 0;
        }
        int i2 = M + i;
        this.O = i2;
        if (this.P) {
            i2 += nm.M(21.0f);
        }
        this.N = i2;
        int M2 = this.P ? nm.M(31.0f) : this.L;
        int i3 = this.N;
        int i4 = this.M;
        this.H.o(i3, M2, i3 + i4, i4 + M2);
        requestLayout();
    }

    public final void g(TLRPC.Document document) {
        String str;
        c87 c87Var;
        nm0 nm0Var = this.a;
        String str2 = (nm0Var == null || (c87Var = nm0Var.g) == null) ? null : c87Var.e;
        File file = TextUtils.isEmpty(str2) ? null : new File(str2);
        String lowerCase = (document == null || (str = document.mime_type) == null) ? "" : str.toLowerCase();
        boolean z = k() && file != null && file.exists() && (lowerCase.startsWith("image/") || lowerCase.equals("video/mp4"));
        boolean k3 = dc7.k3(document);
        this.P = z || k3;
        int M = nm.M(16.0f) + (this.Q ? 0 : this.c);
        this.O = M;
        if (this.P) {
            M += nm.M(21.0f);
        }
        this.N = M;
        int M2 = this.P ? nm.M(31.0f) : this.L;
        int i = this.N;
        int i2 = this.M;
        this.H.o(i, M2, i + i2, i2 + M2);
        ImageReceiver imageReceiver = this.I;
        if (z) {
            imageReceiver.g0(this.O, nm.M(10.0f), nm.M(86.0f), nm.M(86.0f));
            imageReceiver.b0(au5.g(str2), "86_86", null, null, document, 1);
            return;
        }
        if (!k3) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize y = pg4.y(document.thumbs, ex7.q5, false, null, true);
        as9 as9Var = this.W;
        dc7 dc7Var = as9Var == null ? null : as9Var.a.t3;
        imageReceiver.g0(this.O, nm.M(10.0f), nm.M(86.0f), nm.M(86.0f));
        au5 c = y != null ? au5.c(y, document) : null;
        BitmapDrawable i3 = zt5.i(document.thumbs);
        if (dc7Var == null) {
            dc7Var = this.a0;
        }
        imageReceiver.b0(c, "86_86", i3, null, dc7Var, 1);
    }

    @Override // dp9
    public wp9 getCaptionEditText() {
        return this.J.a;
    }

    @Override // zt3
    public int getObserverTag() {
        return this.K;
    }

    @Override // dp9
    public nm0 getRow() {
        return this.a;
    }

    @Override // xje
    public final void h(ArrayList arrayList) {
        this.J.e(arrayList);
    }

    public final TLRPC.Document i() {
        c87 c87Var;
        nm0 nm0Var = this.a;
        if (nm0Var == null || (c87Var = nm0Var.g) == null) {
            return null;
        }
        return c87Var.h;
    }

    @Override // zt3
    public final void j(long j, long j2) {
        this.H.n(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
    }

    public final boolean k() {
        c87 c87Var;
        nm0 nm0Var = this.a;
        return (nm0Var == null || (c87Var = nm0Var.g) == null || !c87Var.a()) ? false : true;
    }

    public final void l() {
        int i;
        float f;
        c87 c87Var;
        TLRPC.Document i2 = i();
        if (i2 == null) {
            return;
        }
        if (this.P) {
            i = this.O;
            f = 97.0f;
        } else {
            i = this.N;
            f = 54.0f;
        }
        int max = Math.max(nm.M(40.0f), (((getMeasuredWidth() > 0 ? getMeasuredWidth() : nm.q.x) - (nm.M(f) + i)) - nm.M(16.0f)) - (this.Q ? this.c : 0));
        float M = nm.M(15.0f);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(M);
        textPaint.setTypeface(nm.o());
        float M2 = nm.M(13.0f);
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(M2);
        String D = pg4.D(i2);
        if (TextUtils.isEmpty(D) && (c87Var = this.a.g) != null && !TextUtils.isEmpty(c87Var.e)) {
            D = new File(this.a.g.e).getName();
        }
        if (D == null) {
            D = "";
        }
        CharSequence ellipsize = TextUtils.ellipsize(D, textPaint, max, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.U = new StaticLayout(ellipsize, textPaint, max, alignment, 1.0f, 0.0f, false);
        long j = i2.size;
        if (j <= 0) {
            c87 c87Var2 = this.a.g;
            j = (c87Var2 == null || TextUtils.isEmpty(c87Var2.e)) ? 0L : new File(this.a.g.e).length();
        }
        this.V = new StaticLayout(nm.j0(j, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007a, code lost:
    
        if (r6.exists() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(boolean z) {
        File M;
        c87 c87Var;
        boolean z2 = this.P;
        ule uleVar = this.r;
        RadialProgress2 radialProgress2 = this.H;
        if (z2) {
            radialProgress2.f(yle.We, yle.Xe, yle.Ye, yle.Ze);
            int i = yle.Sd;
            this.c0 = i;
            radialProgress2.d = yle.u0(i, uleVar);
        } else {
            radialProgress2.f(yle.Te, yle.Ue, yle.fd, yle.gd);
            int i2 = yle.me;
            this.c0 = i2;
            radialProgress2.d = yle.u0(i2, uleVar);
        }
        boolean k = k();
        int i3 = this.n;
        if (k) {
            bu3.q(i3).v(this);
            radialProgress2.n(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            return;
        }
        String t = pg4.t(null, i());
        nm0 nm0Var = this.a;
        if (nm0Var != null && (c87Var = nm0Var.g) != null && !TextUtils.isEmpty(c87Var.e)) {
            M = new File(this.a.g.e);
        }
        if (i() == null) {
            M = null;
        } else {
            pg4.I(i3);
            M = pg4.M(i(), null, false, true);
            if (M == null || !M.exists()) {
                pg4.I(i3);
                M = pg4.M(i(), null, true, true);
            }
        }
        if (M != null && M.exists()) {
            bu3.q(i3).v(this);
            this.T = (byte) 0;
            radialProgress2.setIcon(this.P ? 4 : 5, false, z);
        } else {
            if (TextUtils.isEmpty(t)) {
                return;
            }
            bu3.q(i3).a(t, null, this);
            if (!pg4.I(i3).V(t)) {
                this.T = (byte) 1;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            } else {
                this.T = (byte) 2;
                Float s = zt5.z().s(t);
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
        m(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.R = false;
        this.I.J();
        bu3.q(this.n).v(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        yje textSelectionHelper;
        if (i() != null) {
            boolean z = this.P;
            ule uleVar = this.r;
            if (z && !this.I.g(canvas)) {
                int u0 = yle.u0(yle.re, uleVar);
                Paint paint = this.w;
                paint.setColor(u0);
                canvas.drawRoundRect(this.O, nm.M(10.0f), nm.M(86.0f) + this.O, nm.M(96.0f), nm.M(6.0f), nm.M(6.0f), paint);
            }
            this.H.draw(canvas);
            if (this.P) {
                i = this.O;
                f = 97.0f;
            } else {
                i = this.N;
                f = 54.0f;
            }
            int M = nm.M(f) + i;
            this.x.setColor(yle.u0(yle.oe, uleVar));
            int M2 = nm.M(12.0f);
            if (this.U != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.U.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(yle.u0(yle.Yd, uleVar));
            StaticLayout staticLayout = this.U;
            int M3 = nm.M(2.0f) + M2 + (staticLayout == null ? 0 : staticLayout.getHeight());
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
            canvas.drawRoundRect(nm.M(8.0f) + (this.Q ? 0 : this.c), nm.M(2.0f), (getWidth() - (this.Q ? this.c : 0)) - nm.M(8.0f), nm.M(this.P ? 104.0f : 64.0f), nm.M(8.0f), nm.M(8.0f), this.s);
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
        this.J.g(i6, i5, i3 - i, nm.M(this.P ? 106.0f : 66.0f));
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
        setMeasuredDimension(size, nm.M(this.P ? 106.0f : 66.0f) + this.J.h(i4, i3, size));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Object[] objArr;
        dc7 dc7Var;
        if (motionEvent.getX() >= this.O && motionEvent.getX() <= getWidth() - nm.M(12.0f) && motionEvent.getY() >= nm.M(10.0f)) {
            if (motionEvent.getY() <= nm.M(this.P ? 96.0f : 54.0f)) {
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
                            as9 as9Var = this.W;
                            if (as9Var != null) {
                                nm0 nm0Var = this.a;
                                fs9 fs9Var = as9Var.a;
                                it9 it9Var = (it9) fs9Var.k4.remove(nm0Var.g);
                                if (it9Var != null) {
                                    it9Var.b();
                                }
                                uq9 uq9Var = fs9Var.U3;
                                if (uq9Var != null) {
                                    uq9Var.d();
                                }
                                fs9Var.w3.remove(nm0Var);
                                fs9Var.j3.O(true);
                                uq9 uq9Var2 = fs9Var.U3;
                                if (uq9Var2 != null) {
                                    uq9Var2.h();
                                }
                                fs9Var.s3.onContentChanged();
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
                                if (activity != null && (dc7Var = this.a0) != null) {
                                    nm.v2(dc7Var, activity, this.r, false);
                                }
                            } else {
                                RadialProgress2 radialProgress2 = this.H;
                                int i = this.n;
                                if (b == 1 && i() != null) {
                                    as9 as9Var2 = this.W;
                                    dc7 dc7Var2 = as9Var2 != null ? as9Var2.a.t3 : null;
                                    pg4 I = pg4.I(i);
                                    TLRPC.Document i2 = i();
                                    if (dc7Var2 == null) {
                                        dc7Var2 = this.a0;
                                    }
                                    I.a0(i2, dc7Var2, 1, 1);
                                    this.T = (byte) 2;
                                    radialProgress2.setIcon(3, true, true);
                                } else if (this.T == 2 && i() != null) {
                                    pg4.I(i).g(i());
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

    @Override // rle
    public final void updateColors() {
        this.s.setColor(yle.u0(yle.fg, this.r));
        cp9 cp9Var = this.J;
        if (cp9Var != null) {
            cp9Var.a();
        }
    }

    @Override // zt3
    public final void n(long j, long j2) {
    }
}
