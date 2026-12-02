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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class hl9 extends kk9 implements ptb, yrb, uk9, ks3 {
    public final RadialProgress2 E;
    public final ImageReceiver F;
    public final tk9 G;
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
    public tn9 T;
    public t87 U;
    public TLRPC.Document V;
    public int W;
    public boolean a0;
    public int b0;
    public final int n;
    public final stb r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public hl9(int i, stb stbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = ol.M(10.0f);
        this.I = M;
        int M2 = ol.M(44.0f);
        this.J = M2;
        this.K = ol.M(16.0f);
        this.L = ol.M(16.0f);
        this.W = -1;
        this.b0 = vub.b;
        this.n = i;
        this.r = stbVar;
        setWillNotDraw(false);
        setMinimumHeight(ol.M(66.0f));
        this.H = ms3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, stbVar);
        this.E = radialProgress2;
        radialProgress2.setCircleRadius(ol.M(24.0f));
        int i2 = this.K;
        radialProgress2.p(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.F = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.q0(ol.M(6.0f));
        tk9 tk9Var = new tk9(context, stbVar, new v59(this, (byte) 3));
        this.G = tk9Var;
        addView(tk9Var.a, tye.e(-2, -2, 51));
        updateColors();
    }

    @Override // ks3
    public final void B(boolean z) {
        n(true);
    }

    @Override // ks3
    public final void O(String str) {
        this.E.o(true, 1.0f);
        n(true);
    }

    @Override // uk9
    public final boolean a(int i, int i2) {
        return this.G.f(i, i2);
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.lg));
    }

    @Override // uk9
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
        int i3 = vub.b;
        if (i2 != i3) {
            this.b0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.E;
                stb stbVar = this.r;
                if (radialProgress2 != null && (i = this.W) >= 0) {
                    radialProgress2.d = xtb.v0(i, stbVar);
                }
                if (this.a0 && (getBackground() instanceof em9)) {
                    ((em9) getBackground()).a(xtb.v0(xtb.d6, stbVar));
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override // kk9
    public final void e(int i) {
        int M = ol.M(16.0f);
        if (this.N) {
            i = 0;
        }
        int i2 = M + i;
        this.L = i2;
        if (this.M) {
            i2 += ol.M(21.0f);
        }
        this.K = i2;
        int M2 = this.M ? ol.M(31.0f) : this.I;
        int i3 = this.K;
        int i4 = this.J;
        this.E.p(i3, M2, i3 + i4, i4 + M2);
        requestLayout();
    }

    public final void g(TLRPC.Document document) {
        String str;
        n47 n47Var;
        jl0 jl0Var = this.a;
        String str2 = (jl0Var == null || (n47Var = jl0Var.g) == null) ? null : n47Var.e;
        File file = TextUtils.isEmpty(str2) ? null : new File(str2);
        String lowerCase = (document == null || (str = document.mime_type) == null) ? "" : str.toLowerCase();
        boolean z = j() && file != null && file.exists() && (lowerCase.startsWith("image/") || lowerCase.equals("video/mp4"));
        boolean W2 = t87.W2(document);
        this.M = z || W2;
        int M = ol.M(16.0f) + (this.N ? 0 : this.c);
        this.L = M;
        if (this.M) {
            M += ol.M(21.0f);
        }
        this.K = M;
        int M2 = this.M ? ol.M(31.0f) : this.I;
        int i = this.K;
        int i2 = this.J;
        this.E.p(i, M2, i + i2, i2 + M2);
        ImageReceiver imageReceiver = this.F;
        if (z) {
            imageReceiver.i0(this.L, ol.M(10.0f), ol.M(86.0f), ol.M(86.0f));
            imageReceiver.d0(dr5.g(str2), "86_86", null, null, document, 1);
            return;
        }
        if (!W2) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = qe4.x(document.thumbs, es7.q5, false, null, true);
        tn9 tn9Var = this.T;
        t87 t87Var = tn9Var == null ? null : tn9Var.a.q3;
        imageReceiver.i0(this.L, ol.M(10.0f), ol.M(86.0f), ol.M(86.0f));
        dr5 c = x != null ? dr5.c(x, document) : null;
        BitmapDrawable i3 = cr5.i(document.thumbs);
        if (t87Var == null) {
            t87Var = this.U;
        }
        imageReceiver.d0(c, "86_86", i3, null, t87Var, 1);
    }

    @Override // uk9
    public nl9 getCaptionEditText() {
        return this.G.a;
    }

    @Override // ks3
    public int getObserverTag() {
        return this.H;
    }

    @Override // uk9
    public jl0 getRow() {
        return this.a;
    }

    @Override // ks3
    public final void h(long j, long j2) {
        this.E.o(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
    }

    public final TLRPC.Document i() {
        n47 n47Var;
        jl0 jl0Var = this.a;
        if (jl0Var == null || (n47Var = jl0Var.g) == null) {
            return null;
        }
        return n47Var.h;
    }

    public final boolean j() {
        n47 n47Var;
        jl0 jl0Var = this.a;
        return (jl0Var == null || (n47Var = jl0Var.g) == null || !n47Var.a()) ? false : true;
    }

    @Override // yrb
    public final void k(ArrayList arrayList) {
        this.G.e(arrayList);
    }

    public final void l() {
        int i;
        float f;
        n47 n47Var;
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
        int max = Math.max(ol.M(40.0f), (((getMeasuredWidth() > 0 ? getMeasuredWidth() : ol.q.x) - (ol.M(f) + i)) - ol.M(16.0f)) - (this.N ? this.c : 0));
        float M = ol.M(15.0f);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(M);
        textPaint.setTypeface(ol.o());
        float M2 = ol.M(13.0f);
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(M2);
        String C = qe4.C(i2);
        if (TextUtils.isEmpty(C) && (n47Var = this.a.g) != null && !TextUtils.isEmpty(n47Var.e)) {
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
            n47 n47Var2 = this.a.g;
            j = (n47Var2 == null || TextUtils.isEmpty(n47Var2.e)) ? 0L : new File(this.a.g.e).length();
        }
        this.S = new StaticLayout(ol.j0(j, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007a, code lost:
    
        if (r6.exists() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(boolean z) {
        File L;
        n47 n47Var;
        boolean z2 = this.M;
        stb stbVar = this.r;
        RadialProgress2 radialProgress2 = this.E;
        if (z2) {
            radialProgress2.g(xtb.cf, xtb.df, xtb.ef, xtb.ff);
            int i = xtb.Yd;
            this.W = i;
            radialProgress2.d = xtb.v0(i, stbVar);
        } else {
            radialProgress2.g(xtb.Ze, xtb.af, xtb.ld, xtb.md);
            int i2 = xtb.se;
            this.W = i2;
            radialProgress2.d = xtb.v0(i2, stbVar);
        }
        boolean j = j();
        int i3 = this.n;
        if (j) {
            ms3.q(i3).v(this);
            radialProgress2.o(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            return;
        }
        String s = qe4.s(null, i());
        jl0 jl0Var = this.a;
        if (jl0Var != null && (n47Var = jl0Var.g) != null && !TextUtils.isEmpty(n47Var.e)) {
            L = new File(this.a.g.e);
        }
        if (i() == null) {
            L = null;
        } else {
            qe4.H(i3);
            L = qe4.L(i(), null, false, true);
            if (L == null || !L.exists()) {
                qe4.H(i3);
                L = qe4.L(i(), null, true, true);
            }
        }
        if (L != null && L.exists()) {
            ms3.q(i3).v(this);
            this.Q = (byte) 0;
            radialProgress2.setIcon(this.M ? 4 : 5, false, z);
        } else {
            if (TextUtils.isEmpty(s)) {
                return;
            }
            ms3.q(i3).a(s, null, this);
            if (!qe4.H(i3).U(s)) {
                this.Q = (byte) 1;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            } else {
                this.Q = (byte) 2;
                Float s2 = cr5.z().s(s);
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
        ms3.q(this.n).v(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        zrb textSelectionHelper;
        if (i() != null) {
            boolean z = this.M;
            stb stbVar = this.r;
            if (z && !this.F.h(canvas, null)) {
                int v0 = xtb.v0(xtb.xe, stbVar);
                Paint paint = this.w;
                paint.setColor(v0);
                canvas.drawRoundRect(this.L, ol.M(10.0f), ol.M(86.0f) + this.L, ol.M(96.0f), ol.M(6.0f), ol.M(6.0f), paint);
            }
            this.E.draw(canvas);
            if (this.M) {
                i = this.L;
                f = 97.0f;
            } else {
                i = this.K;
                f = 54.0f;
            }
            int M = ol.M(f) + i;
            this.x.setColor(xtb.v0(xtb.ue, stbVar));
            int M2 = ol.M(12.0f);
            if (this.R != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.R.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(xtb.v0(xtb.ee, stbVar));
            StaticLayout staticLayout = this.R;
            int M3 = ol.M(2.0f) + M2 + (staticLayout == null ? 0 : staticLayout.getHeight());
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
            canvas.drawRoundRect(ol.M(8.0f) + (this.N ? 0 : this.c), ol.M(2.0f), (getWidth() - (this.N ? this.c : 0)) - ol.M(8.0f), ol.M(this.M ? 104.0f : 64.0f), ol.M(8.0f), ol.M(8.0f), this.s);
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
        this.G.g(i6, i5, i3 - i, ol.M(this.M ? 106.0f : 66.0f));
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
        setMeasuredDimension(size, ol.M(this.M ? 106.0f : 66.0f) + this.G.h(i4, i3, size));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Object[] objArr;
        t87 t87Var;
        if (motionEvent.getX() >= this.L && motionEvent.getX() <= getWidth() - ol.M(12.0f) && motionEvent.getY() >= ol.M(10.0f)) {
            if (motionEvent.getY() <= ol.M(this.M ? 96.0f : 54.0f)) {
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
                            tn9 tn9Var = this.T;
                            if (tn9Var != null) {
                                jl0 jl0Var = this.a;
                                yn9 yn9Var = tn9Var.a;
                                cp9 cp9Var = (cp9) yn9Var.h4.remove(jl0Var.g);
                                if (cp9Var != null) {
                                    cp9Var.b();
                                }
                                lm9 lm9Var = yn9Var.R3;
                                if (lm9Var != null) {
                                    lm9Var.d();
                                }
                                yn9Var.t3.remove(jl0Var);
                                yn9Var.g3.O(true);
                                lm9 lm9Var2 = yn9Var.R3;
                                if (lm9Var2 != null) {
                                    lm9Var2.h();
                                }
                                yn9Var.p3.onContentChanged();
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
                                if (activity != null && (t87Var = this.U) != null) {
                                    ol.s2(t87Var, activity, this.r, false);
                                }
                            } else {
                                RadialProgress2 radialProgress2 = this.E;
                                int i = this.n;
                                if (b == 1 && i() != null) {
                                    tn9 tn9Var2 = this.T;
                                    t87 t87Var2 = tn9Var2 != null ? tn9Var2.a.q3 : null;
                                    qe4 H = qe4.H(i);
                                    TLRPC.Document i2 = i();
                                    if (t87Var2 == null) {
                                        t87Var2 = this.U;
                                    }
                                    H.Z(i2, t87Var2, 1, 1);
                                    this.Q = (byte) 2;
                                    radialProgress2.setIcon(3, true, true);
                                } else if (this.Q == 2 && i() != null) {
                                    qe4.H(i).g(i());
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

    @Override // ptb
    public final void updateColors() {
        this.s.setColor(xtb.v0(xtb.lg, this.r));
        tk9 tk9Var = this.G;
        if (tk9Var != null) {
            tk9Var.a();
        }
    }

    @Override // ks3
    public final void m(long j, long j2) {
    }
}
