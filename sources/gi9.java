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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class gi9 extends jh9 implements hqb, pob, th9, tq3 {
    public final RadialProgress2 E;
    public final ImageReceiver F;
    public final sh9 G;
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
    public sk9 T;
    public y57 U;
    public TLRPC.Document V;
    public int W;
    public boolean a0;
    public int b0;
    public final int n;
    public final kqb r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public gi9(int i, kqb kqbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = gl.M(10.0f);
        this.I = M;
        int M2 = gl.M(44.0f);
        this.J = M2;
        this.K = gl.M(16.0f);
        this.L = gl.M(16.0f);
        this.W = -1;
        this.b0 = nrb.b;
        this.n = i;
        this.r = kqbVar;
        setWillNotDraw(false);
        setMinimumHeight(gl.M(66.0f));
        this.H = vq3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, kqbVar);
        this.E = radialProgress2;
        radialProgress2.setCircleRadius(gl.M(24.0f));
        int i2 = this.K;
        radialProgress2.p(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.F = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.q0(gl.M(6.0f));
        sh9 sh9Var = new sh9(context, kqbVar, new t29(this, (byte) 3));
        this.G = sh9Var;
        addView(sh9Var.a, que.e(-2, -2, 51));
        updateColors();
    }

    @Override // tq3
    public final void B(boolean z) {
        n(true);
    }

    @Override // tq3
    public final void M(String str) {
        this.E.o(true, 1.0f);
        n(true);
    }

    @Override // th9
    public final boolean a(int i, int i2) {
        return this.G.f(i, i2);
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.lg));
    }

    @Override // th9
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
        int i3 = nrb.b;
        if (i2 != i3) {
            this.b0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.E;
                kqb kqbVar = this.r;
                if (radialProgress2 != null && (i = this.W) >= 0) {
                    radialProgress2.d = pqb.v0(i, kqbVar);
                }
                if (this.a0 && (getBackground() instanceof dj9)) {
                    ((dj9) getBackground()).a(pqb.v0(pqb.d6, kqbVar));
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override // jh9
    public final void e(int i) {
        int M = gl.M(16.0f);
        if (this.N) {
            i = 0;
        }
        int i2 = M + i;
        this.L = i2;
        if (this.M) {
            i2 += gl.M(21.0f);
        }
        this.K = i2;
        int M2 = this.M ? gl.M(31.0f) : this.I;
        int i3 = this.K;
        int i4 = this.J;
        this.E.p(i3, M2, i3 + i4, i4 + M2);
        requestLayout();
    }

    public final void g(TLRPC.Document document) {
        String str;
        t17 t17Var;
        mk0 mk0Var = this.a;
        String str2 = (mk0Var == null || (t17Var = mk0Var.g) == null) ? null : t17Var.e;
        File file = TextUtils.isEmpty(str2) ? null : new File(str2);
        String lowerCase = (document == null || (str = document.mime_type) == null) ? "" : str.toLowerCase();
        boolean z = j() && file != null && file.exists() && (lowerCase.startsWith("image/") || lowerCase.equals("video/mp4"));
        boolean W2 = y57.W2(document);
        this.M = z || W2;
        int M = gl.M(16.0f) + (this.N ? 0 : this.c);
        this.L = M;
        if (this.M) {
            M += gl.M(21.0f);
        }
        this.K = M;
        int M2 = this.M ? gl.M(31.0f) : this.I;
        int i = this.K;
        int i2 = this.J;
        this.E.p(i, M2, i + i2, i2 + M2);
        ImageReceiver imageReceiver = this.F;
        if (z) {
            imageReceiver.i0(this.L, gl.M(10.0f), gl.M(86.0f), gl.M(86.0f));
            imageReceiver.d0(io5.g(str2), "86_86", null, null, document, 1);
            return;
        }
        if (!W2) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = tc4.x(document.thumbs, ep7.q5, false, null, true);
        sk9 sk9Var = this.T;
        y57 y57Var = sk9Var == null ? null : sk9Var.a.q3;
        imageReceiver.i0(this.L, gl.M(10.0f), gl.M(86.0f), gl.M(86.0f));
        io5 c = x != null ? io5.c(x, document) : null;
        BitmapDrawable i3 = ho5.i(document.thumbs);
        if (y57Var == null) {
            y57Var = this.U;
        }
        imageReceiver.d0(c, "86_86", i3, null, y57Var, 1);
    }

    @Override // th9
    public mi9 getCaptionEditText() {
        return this.G.a;
    }

    @Override // tq3
    public int getObserverTag() {
        return this.H;
    }

    @Override // th9
    public mk0 getRow() {
        return this.a;
    }

    public final TLRPC.Document h() {
        t17 t17Var;
        mk0 mk0Var = this.a;
        if (mk0Var == null || (t17Var = mk0Var.g) == null) {
            return null;
        }
        return t17Var.h;
    }

    @Override // tq3
    public final void i(long j, long j2) {
        this.E.o(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
    }

    public final boolean j() {
        t17 t17Var;
        mk0 mk0Var = this.a;
        return (mk0Var == null || (t17Var = mk0Var.g) == null || !t17Var.a()) ? false : true;
    }

    @Override // pob
    public final void k(ArrayList arrayList) {
        this.G.e(arrayList);
    }

    public final void m() {
        int i;
        float f;
        t17 t17Var;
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
        int max = Math.max(gl.M(40.0f), (((getMeasuredWidth() > 0 ? getMeasuredWidth() : gl.q.x) - (gl.M(f) + i)) - gl.M(16.0f)) - (this.N ? this.c : 0));
        float M = gl.M(15.0f);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(M);
        textPaint.setTypeface(gl.o());
        float M2 = gl.M(13.0f);
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(M2);
        String C = tc4.C(h);
        if (TextUtils.isEmpty(C) && (t17Var = this.a.g) != null && !TextUtils.isEmpty(t17Var.e)) {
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
            t17 t17Var2 = this.a.g;
            j = (t17Var2 == null || TextUtils.isEmpty(t17Var2.e)) ? 0L : new File(this.a.g.e).length();
        }
        this.S = new StaticLayout(gl.j0(j, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007a, code lost:
    
        if (r6.exists() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(boolean z) {
        File K;
        t17 t17Var;
        boolean z2 = this.M;
        kqb kqbVar = this.r;
        RadialProgress2 radialProgress2 = this.E;
        if (z2) {
            radialProgress2.g(pqb.cf, pqb.df, pqb.ef, pqb.ff);
            int i = pqb.Yd;
            this.W = i;
            radialProgress2.d = pqb.v0(i, kqbVar);
        } else {
            radialProgress2.g(pqb.Ze, pqb.af, pqb.ld, pqb.md);
            int i2 = pqb.se;
            this.W = i2;
            radialProgress2.d = pqb.v0(i2, kqbVar);
        }
        boolean j = j();
        int i3 = this.n;
        if (j) {
            vq3.q(i3).v(this);
            radialProgress2.o(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            return;
        }
        String s = tc4.s(null, h());
        mk0 mk0Var = this.a;
        if (mk0Var != null && (t17Var = mk0Var.g) != null && !TextUtils.isEmpty(t17Var.e)) {
            K = new File(this.a.g.e);
        }
        if (h() == null) {
            K = null;
        } else {
            tc4.H(i3);
            K = tc4.K(h(), null, false, true);
            if (K == null || !K.exists()) {
                tc4.H(i3);
                K = tc4.K(h(), null, true, true);
            }
        }
        if (K != null && K.exists()) {
            vq3.q(i3).v(this);
            this.Q = (byte) 0;
            radialProgress2.setIcon(this.M ? 4 : 5, false, z);
        } else {
            if (TextUtils.isEmpty(s)) {
                return;
            }
            vq3.q(i3).a(s, null, this);
            if (!tc4.H(i3).T(s)) {
                this.Q = (byte) 1;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            } else {
                this.Q = (byte) 2;
                Float s2 = ho5.z().s(s);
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
        vq3.q(this.n).v(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        qob textSelectionHelper;
        if (h() != null) {
            boolean z = this.M;
            kqb kqbVar = this.r;
            if (z && !this.F.h(canvas, null)) {
                int v0 = pqb.v0(pqb.xe, kqbVar);
                Paint paint = this.w;
                paint.setColor(v0);
                canvas.drawRoundRect(this.L, gl.M(10.0f), gl.M(86.0f) + this.L, gl.M(96.0f), gl.M(6.0f), gl.M(6.0f), paint);
            }
            this.E.draw(canvas);
            if (this.M) {
                i = this.L;
                f = 97.0f;
            } else {
                i = this.K;
                f = 54.0f;
            }
            int M = gl.M(f) + i;
            this.x.setColor(pqb.v0(pqb.ue, kqbVar));
            int M2 = gl.M(12.0f);
            if (this.R != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.R.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(pqb.v0(pqb.ee, kqbVar));
            StaticLayout staticLayout = this.R;
            int M3 = gl.M(2.0f) + M2 + (staticLayout == null ? 0 : staticLayout.getHeight());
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
            canvas.drawRoundRect(gl.M(8.0f) + (this.N ? 0 : this.c), gl.M(2.0f), (getWidth() - (this.N ? this.c : 0)) - gl.M(8.0f), gl.M(this.M ? 104.0f : 64.0f), gl.M(8.0f), gl.M(8.0f), this.s);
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
        this.G.g(i6, i5, i3 - i, gl.M(this.M ? 106.0f : 66.0f));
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
        setMeasuredDimension(size, gl.M(this.M ? 106.0f : 66.0f) + this.G.h(i4, i3, size));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Object[] objArr;
        y57 y57Var;
        if (motionEvent.getX() >= this.L && motionEvent.getX() <= getWidth() - gl.M(12.0f) && motionEvent.getY() >= gl.M(10.0f)) {
            if (motionEvent.getY() <= gl.M(this.M ? 96.0f : 54.0f)) {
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
                            sk9 sk9Var = this.T;
                            if (sk9Var != null) {
                                mk0 mk0Var = this.a;
                                xk9 xk9Var = sk9Var.a;
                                am9 am9Var = (am9) xk9Var.h4.remove(mk0Var.g);
                                if (am9Var != null) {
                                    am9Var.b();
                                }
                                kj9 kj9Var = xk9Var.R3;
                                if (kj9Var != null) {
                                    kj9Var.d();
                                }
                                xk9Var.t3.remove(mk0Var);
                                xk9Var.g3.O(true);
                                kj9 kj9Var2 = xk9Var.R3;
                                if (kj9Var2 != null) {
                                    kj9Var2.h();
                                }
                                xk9Var.p3.onContentChanged();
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
                                if (activity != null && (y57Var = this.U) != null) {
                                    gl.s2(y57Var, activity, this.r, false);
                                }
                            } else {
                                RadialProgress2 radialProgress2 = this.E;
                                int i = this.n;
                                if (b == 1 && h() != null) {
                                    sk9 sk9Var2 = this.T;
                                    y57 y57Var2 = sk9Var2 != null ? sk9Var2.a.q3 : null;
                                    tc4 H = tc4.H(i);
                                    TLRPC.Document h = h();
                                    if (y57Var2 == null) {
                                        y57Var2 = this.U;
                                    }
                                    H.Y(h, y57Var2, 1, 1);
                                    this.Q = (byte) 2;
                                    radialProgress2.setIcon(3, true, true);
                                } else if (this.Q == 2 && h() != null) {
                                    tc4.H(i).g(h());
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

    @Override // hqb
    public final void updateColors() {
        this.s.setColor(pqb.v0(pqb.lg, this.r));
        sh9 sh9Var = this.G;
        if (sh9Var != null) {
            sh9Var.a();
        }
    }

    @Override // tq3
    public final void l(long j, long j2) {
    }
}
