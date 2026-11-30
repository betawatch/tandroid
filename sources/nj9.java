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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class nj9 extends qi9 implements qrb, xpb, aj9, wq3 {
    public final RadialProgress2 E;
    public final ImageReceiver F;
    public final zi9 G;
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
    public zl9 T;
    public a77 U;
    public TLRPC.Document V;
    public int W;
    public boolean a0;
    public int b0;
    public final int n;
    public final trb r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public nj9(int i, trb trbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = hl.M(10.0f);
        this.I = M;
        int M2 = hl.M(44.0f);
        this.J = M2;
        this.K = hl.M(16.0f);
        this.L = hl.M(16.0f);
        this.W = -1;
        this.b0 = vsb.b;
        this.n = i;
        this.r = trbVar;
        setWillNotDraw(false);
        setMinimumHeight(hl.M(66.0f));
        this.H = yq3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, trbVar);
        this.E = radialProgress2;
        radialProgress2.setCircleRadius(hl.M(24.0f));
        int i2 = this.K;
        radialProgress2.p(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.F = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.q0(hl.M(6.0f));
        zi9 zi9Var = new zi9(context, trbVar, new d39(this, (byte) 4));
        this.G = zi9Var;
        addView(zi9Var.a, rwe.e(-2, -2, 51));
        updateColors();
    }

    @Override // wq3
    public final void A(boolean z) {
        n(true);
    }

    @Override // wq3
    public final void M(String str) {
        this.E.o(true, 1.0f);
        n(true);
    }

    @Override // aj9
    public final boolean a(int i, int i2) {
        return this.G.f(i, i2);
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.lg));
    }

    @Override // aj9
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
        int i3 = vsb.b;
        if (i2 != i3) {
            this.b0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.E;
                trb trbVar = this.r;
                if (radialProgress2 != null && (i = this.W) >= 0) {
                    radialProgress2.d = xrb.v0(i, trbVar);
                }
                if (this.a0 && (getBackground() instanceof kk9)) {
                    ((kk9) getBackground()).a(xrb.v0(xrb.d6, trbVar));
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override // qi9
    public final void e(int i) {
        int M = hl.M(16.0f);
        if (this.N) {
            i = 0;
        }
        int i2 = M + i;
        this.L = i2;
        if (this.M) {
            i2 += hl.M(21.0f);
        }
        this.K = i2;
        int M2 = this.M ? hl.M(31.0f) : this.I;
        int i3 = this.K;
        int i4 = this.J;
        this.E.p(i3, M2, i3 + i4, i4 + M2);
        requestLayout();
    }

    public final void g(TLRPC.Document document) {
        String str;
        v27 v27Var;
        mk0 mk0Var = this.a;
        String str2 = (mk0Var == null || (v27Var = mk0Var.g) == null) ? null : v27Var.e;
        File file = TextUtils.isEmpty(str2) ? null : new File(str2);
        String lowerCase = (document == null || (str = document.mime_type) == null) ? "" : str.toLowerCase();
        boolean z = j() && file != null && file.exists() && (lowerCase.startsWith("image/") || lowerCase.equals("video/mp4"));
        boolean W2 = a77.W2(document);
        this.M = z || W2;
        int M = hl.M(16.0f) + (this.N ? 0 : this.c);
        this.L = M;
        if (this.M) {
            M += hl.M(21.0f);
        }
        this.K = M;
        int M2 = this.M ? hl.M(31.0f) : this.I;
        int i = this.K;
        int i2 = this.J;
        this.E.p(i, M2, i + i2, i2 + M2);
        ImageReceiver imageReceiver = this.F;
        if (z) {
            imageReceiver.i0(this.L, hl.M(10.0f), hl.M(86.0f), hl.M(86.0f));
            imageReceiver.d0(mp5.g(str2), "86_86", null, null, document, 1);
            return;
        }
        if (!W2) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = zc4.x(document.thumbs, lq7.q5, false, null, true);
        zl9 zl9Var = this.T;
        a77 a77Var = zl9Var == null ? null : zl9Var.a.q3;
        imageReceiver.i0(this.L, hl.M(10.0f), hl.M(86.0f), hl.M(86.0f));
        mp5 c = x != null ? mp5.c(x, document) : null;
        BitmapDrawable i3 = lp5.i(document.thumbs);
        if (a77Var == null) {
            a77Var = this.U;
        }
        imageReceiver.d0(c, "86_86", i3, null, a77Var, 1);
    }

    @Override // aj9
    public tj9 getCaptionEditText() {
        return this.G.a;
    }

    @Override // wq3
    public int getObserverTag() {
        return this.H;
    }

    @Override // aj9
    public mk0 getRow() {
        return this.a;
    }

    @Override // wq3
    public final void h(long j, long j2) {
        this.E.o(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
    }

    public final TLRPC.Document i() {
        v27 v27Var;
        mk0 mk0Var = this.a;
        if (mk0Var == null || (v27Var = mk0Var.g) == null) {
            return null;
        }
        return v27Var.h;
    }

    public final boolean j() {
        v27 v27Var;
        mk0 mk0Var = this.a;
        return (mk0Var == null || (v27Var = mk0Var.g) == null || !v27Var.a()) ? false : true;
    }

    @Override // xpb
    public final void k(ArrayList arrayList) {
        this.G.e(arrayList);
    }

    public final void m() {
        int i;
        float f;
        v27 v27Var;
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
        int max = Math.max(hl.M(40.0f), (((getMeasuredWidth() > 0 ? getMeasuredWidth() : hl.q.x) - (hl.M(f) + i)) - hl.M(16.0f)) - (this.N ? this.c : 0));
        float M = hl.M(15.0f);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(M);
        textPaint.setTypeface(hl.o());
        float M2 = hl.M(13.0f);
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(M2);
        String C = zc4.C(i2);
        if (TextUtils.isEmpty(C) && (v27Var = this.a.g) != null && !TextUtils.isEmpty(v27Var.e)) {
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
            v27 v27Var2 = this.a.g;
            j = (v27Var2 == null || TextUtils.isEmpty(v27Var2.e)) ? 0L : new File(this.a.g.e).length();
        }
        this.S = new StaticLayout(hl.j0(j, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007a, code lost:
    
        if (r6.exists() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(boolean z) {
        File K;
        v27 v27Var;
        boolean z2 = this.M;
        trb trbVar = this.r;
        RadialProgress2 radialProgress2 = this.E;
        if (z2) {
            radialProgress2.g(xrb.cf, xrb.df, xrb.ef, xrb.ff);
            int i = xrb.Yd;
            this.W = i;
            radialProgress2.d = xrb.v0(i, trbVar);
        } else {
            radialProgress2.g(xrb.Ze, xrb.af, xrb.ld, xrb.md);
            int i2 = xrb.se;
            this.W = i2;
            radialProgress2.d = xrb.v0(i2, trbVar);
        }
        boolean j = j();
        int i3 = this.n;
        if (j) {
            yq3.q(i3).v(this);
            radialProgress2.o(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            return;
        }
        String s = zc4.s(null, i());
        mk0 mk0Var = this.a;
        if (mk0Var != null && (v27Var = mk0Var.g) != null && !TextUtils.isEmpty(v27Var.e)) {
            K = new File(this.a.g.e);
        }
        if (i() == null) {
            K = null;
        } else {
            zc4.H(i3);
            K = zc4.K(i(), null, false, true);
            if (K == null || !K.exists()) {
                zc4.H(i3);
                K = zc4.K(i(), null, true, true);
            }
        }
        if (K != null && K.exists()) {
            yq3.q(i3).v(this);
            this.Q = (byte) 0;
            radialProgress2.setIcon(this.M ? 4 : 5, false, z);
        } else {
            if (TextUtils.isEmpty(s)) {
                return;
            }
            yq3.q(i3).a(s, null, this);
            if (!zc4.H(i3).T(s)) {
                this.Q = (byte) 1;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            } else {
                this.Q = (byte) 2;
                Float s2 = lp5.z().s(s);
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
        yq3.q(this.n).v(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        ypb textSelectionHelper;
        if (i() != null) {
            boolean z = this.M;
            trb trbVar = this.r;
            if (z && !this.F.h(canvas, null)) {
                int v0 = xrb.v0(xrb.xe, trbVar);
                Paint paint = this.w;
                paint.setColor(v0);
                canvas.drawRoundRect(this.L, hl.M(10.0f), hl.M(86.0f) + this.L, hl.M(96.0f), hl.M(6.0f), hl.M(6.0f), paint);
            }
            this.E.draw(canvas);
            if (this.M) {
                i = this.L;
                f = 97.0f;
            } else {
                i = this.K;
                f = 54.0f;
            }
            int M = hl.M(f) + i;
            this.x.setColor(xrb.v0(xrb.ue, trbVar));
            int M2 = hl.M(12.0f);
            if (this.R != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.R.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(xrb.v0(xrb.ee, trbVar));
            StaticLayout staticLayout = this.R;
            int M3 = hl.M(2.0f) + M2 + (staticLayout == null ? 0 : staticLayout.getHeight());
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
            canvas.drawRoundRect(hl.M(8.0f) + (this.N ? 0 : this.c), hl.M(2.0f), (getWidth() - (this.N ? this.c : 0)) - hl.M(8.0f), hl.M(this.M ? 104.0f : 64.0f), hl.M(8.0f), hl.M(8.0f), this.s);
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
        this.G.g(i6, i5, i3 - i, hl.M(this.M ? 106.0f : 66.0f));
        m();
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
        setMeasuredDimension(size, hl.M(this.M ? 106.0f : 66.0f) + this.G.h(i4, i3, size));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Object[] objArr;
        a77 a77Var;
        if (motionEvent.getX() >= this.L && motionEvent.getX() <= getWidth() - hl.M(12.0f) && motionEvent.getY() >= hl.M(10.0f)) {
            if (motionEvent.getY() <= hl.M(this.M ? 96.0f : 54.0f)) {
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
                            zl9 zl9Var = this.T;
                            if (zl9Var != null) {
                                mk0 mk0Var = this.a;
                                em9 em9Var = zl9Var.a;
                                hn9 hn9Var = (hn9) em9Var.h4.remove(mk0Var.g);
                                if (hn9Var != null) {
                                    hn9Var.b();
                                }
                                rk9 rk9Var = em9Var.R3;
                                if (rk9Var != null) {
                                    rk9Var.d();
                                }
                                em9Var.t3.remove(mk0Var);
                                em9Var.g3.O(true);
                                rk9 rk9Var2 = em9Var.R3;
                                if (rk9Var2 != null) {
                                    rk9Var2.h();
                                }
                                em9Var.p3.onContentChanged();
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
                                if (activity != null && (a77Var = this.U) != null) {
                                    hl.s2(a77Var, activity, this.r, false);
                                }
                            } else {
                                RadialProgress2 radialProgress2 = this.E;
                                int i = this.n;
                                if (b == 1 && i() != null) {
                                    zl9 zl9Var2 = this.T;
                                    a77 a77Var2 = zl9Var2 != null ? zl9Var2.a.q3 : null;
                                    zc4 H = zc4.H(i);
                                    TLRPC.Document i2 = i();
                                    if (a77Var2 == null) {
                                        a77Var2 = this.U;
                                    }
                                    H.Y(i2, a77Var2, 1, 1);
                                    this.Q = (byte) 2;
                                    radialProgress2.setIcon(3, true, true);
                                } else if (this.Q == 2 && i() != null) {
                                    zc4.H(i).g(i());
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

    @Override // qrb
    public final void updateColors() {
        this.s.setColor(xrb.v0(xrb.lg, this.r));
        zi9 zi9Var = this.G;
        if (zi9Var != null) {
            zi9Var.a();
        }
    }

    @Override // wq3
    public final void l(long j, long j2) {
    }
}
