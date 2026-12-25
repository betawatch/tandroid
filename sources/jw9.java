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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class jw9 extends lv9 implements w6c, e5c, wv9, ex3 {
    public final RadialProgress2 H;
    public final ImageReceiver I;
    public final vv9 J;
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
    public vy9 W;
    public qh7 a0;
    public TLRPC.Document b0;
    public int c0;
    public boolean d0;
    public int e0;
    public final int n;
    public final z6c r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public jw9(int i, z6c z6cVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = cn.M(10.0f);
        this.L = M;
        int M2 = cn.M(44.0f);
        this.M = M2;
        this.N = cn.M(16.0f);
        this.O = cn.M(16.0f);
        this.c0 = -1;
        this.e0 = f8c.b;
        this.n = i;
        this.r = z6cVar;
        setWillNotDraw(false);
        setMinimumHeight(cn.M(66.0f));
        this.K = gx3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, z6cVar);
        this.H = radialProgress2;
        radialProgress2.setCircleRadius(cn.M(24.0f));
        int i2 = this.N;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.p0(cn.M(6.0f));
        vv9 vv9Var = new vv9(context, z6cVar, new r29(this, (byte) 7));
        this.J = vv9Var;
        addView(vv9Var.a, eff.e(-2, -2, 51));
        updateColors();
    }

    @Override // ex3
    public final void G(boolean z) {
        m(true);
    }

    @Override // ex3
    public final void S(String str) {
        this.H.n(true, 1.0f);
        m(true);
    }

    @Override // wv9
    public final boolean a(int i, int i2) {
        return this.J.f(i, i2);
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.fg));
    }

    @Override // wv9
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
        int i3 = f8c.b;
        if (i2 != i3) {
            this.e0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.H;
                z6c z6cVar = this.r;
                if (radialProgress2 != null && (i = this.c0) >= 0) {
                    radialProgress2.d = d7c.u0(i, z6cVar);
                }
                if (this.d0 && (getBackground() instanceof hx9)) {
                    ((hx9) getBackground()).a(d7c.u0(d7c.X5, z6cVar));
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override // lv9
    public final void e(int i) {
        int M = cn.M(16.0f);
        if (this.Q) {
            i = 0;
        }
        int i2 = M + i;
        this.O = i2;
        if (this.P) {
            i2 += cn.M(21.0f);
        }
        this.N = i2;
        int M2 = this.P ? cn.M(31.0f) : this.L;
        int i3 = this.N;
        int i4 = this.M;
        this.H.o(i3, M2, i3 + i4, i4 + M2);
        requestLayout();
    }

    @Override // e5c
    public final void g(ArrayList arrayList) {
        this.J.e(arrayList);
    }

    @Override // wv9
    public pw9 getCaptionEditText() {
        return this.J.a;
    }

    @Override // ex3
    public int getObserverTag() {
        return this.K;
    }

    @Override // wv9
    public mn0 getRow() {
        return this.a;
    }

    public final void h(TLRPC.Document document) {
        String str;
        ld7 ld7Var;
        mn0 mn0Var = this.a;
        String str2 = (mn0Var == null || (ld7Var = mn0Var.g) == null) ? null : ld7Var.e;
        File file = TextUtils.isEmpty(str2) ? null : new File(str2);
        String lowerCase = (document == null || (str = document.mime_type) == null) ? "" : str.toLowerCase();
        boolean z = k() && file != null && file.exists() && (lowerCase.startsWith("image/") || lowerCase.equals("video/mp4"));
        boolean i3 = qh7.i3(document);
        this.P = z || i3;
        int M = cn.M(16.0f) + (this.Q ? 0 : this.c);
        this.O = M;
        if (this.P) {
            M += cn.M(21.0f);
        }
        this.N = M;
        int M2 = this.P ? cn.M(31.0f) : this.L;
        int i = this.N;
        int i2 = this.M;
        this.H.o(i, M2, i + i2, i2 + M2);
        ImageReceiver imageReceiver = this.I;
        if (z) {
            imageReceiver.h0(this.O, cn.M(10.0f), cn.M(86.0f), cn.M(86.0f));
            imageReceiver.c0(tz5.g(str2), "86_86", null, null, document, 1);
            return;
        }
        if (!i3) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize y = mk4.y(document.thumbs, v28.q5, false, null, true);
        vy9 vy9Var = this.W;
        qh7 qh7Var = vy9Var == null ? null : vy9Var.a.t3;
        imageReceiver.h0(this.O, cn.M(10.0f), cn.M(86.0f), cn.M(86.0f));
        tz5 c = y != null ? tz5.c(y, document) : null;
        BitmapDrawable i4 = sz5.i(document.thumbs);
        if (qh7Var == null) {
            qh7Var = this.a0;
        }
        imageReceiver.c0(c, "86_86", i4, null, qh7Var, 1);
    }

    @Override // ex3
    public final void i(long j, long j2) {
        this.H.n(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
    }

    public final TLRPC.Document j() {
        ld7 ld7Var;
        mn0 mn0Var = this.a;
        if (mn0Var == null || (ld7Var = mn0Var.g) == null) {
            return null;
        }
        return ld7Var.h;
    }

    public final boolean k() {
        ld7 ld7Var;
        mn0 mn0Var = this.a;
        return (mn0Var == null || (ld7Var = mn0Var.g) == null || !ld7Var.a()) ? false : true;
    }

    public final void l() {
        int i;
        float f;
        ld7 ld7Var;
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
        int max = Math.max(cn.M(40.0f), (((getMeasuredWidth() > 0 ? getMeasuredWidth() : cn.q.x) - (cn.M(f) + i)) - cn.M(16.0f)) - (this.Q ? this.c : 0));
        float M = cn.M(15.0f);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(M);
        textPaint.setTypeface(cn.o());
        float M2 = cn.M(13.0f);
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(M2);
        String D = mk4.D(j);
        if (TextUtils.isEmpty(D) && (ld7Var = this.a.g) != null && !TextUtils.isEmpty(ld7Var.e)) {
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
            ld7 ld7Var2 = this.a.g;
            j2 = (ld7Var2 == null || TextUtils.isEmpty(ld7Var2.e)) ? 0L : new File(this.a.g.e).length();
        }
        this.V = new StaticLayout(cn.j0(j2, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007a, code lost:
    
        if (r6.exists() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(boolean z) {
        File M;
        ld7 ld7Var;
        boolean z2 = this.P;
        z6c z6cVar = this.r;
        RadialProgress2 radialProgress2 = this.H;
        if (z2) {
            radialProgress2.f(d7c.We, d7c.Xe, d7c.Ye, d7c.Ze);
            int i = d7c.Sd;
            this.c0 = i;
            radialProgress2.d = d7c.u0(i, z6cVar);
        } else {
            radialProgress2.f(d7c.Te, d7c.Ue, d7c.fd, d7c.gd);
            int i2 = d7c.me;
            this.c0 = i2;
            radialProgress2.d = d7c.u0(i2, z6cVar);
        }
        boolean k = k();
        int i3 = this.n;
        if (k) {
            gx3.q(i3).v(this);
            radialProgress2.n(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            return;
        }
        String t = mk4.t(null, j());
        mn0 mn0Var = this.a;
        if (mn0Var != null && (ld7Var = mn0Var.g) != null && !TextUtils.isEmpty(ld7Var.e)) {
            M = new File(this.a.g.e);
        }
        if (j() == null) {
            M = null;
        } else {
            mk4.I(i3);
            M = mk4.M(j(), null, false, true);
            if (M == null || !M.exists()) {
                mk4.I(i3);
                M = mk4.M(j(), null, true, true);
            }
        }
        if (M != null && M.exists()) {
            gx3.q(i3).v(this);
            this.T = (byte) 0;
            radialProgress2.setIcon(this.P ? 4 : 5, false, z);
        } else {
            if (TextUtils.isEmpty(t)) {
                return;
            }
            gx3.q(i3).a(t, null, this);
            if (!mk4.I(i3).V(t)) {
                this.T = (byte) 1;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            } else {
                this.T = (byte) 2;
                Float s = sz5.z().s(t);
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
        gx3.q(this.n).v(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        f5c textSelectionHelper;
        if (j() != null) {
            boolean z = this.P;
            z6c z6cVar = this.r;
            if (z && !this.I.g(canvas)) {
                int u0 = d7c.u0(d7c.re, z6cVar);
                Paint paint = this.w;
                paint.setColor(u0);
                canvas.drawRoundRect(this.O, cn.M(10.0f), cn.M(86.0f) + this.O, cn.M(96.0f), cn.M(6.0f), cn.M(6.0f), paint);
            }
            this.H.draw(canvas);
            if (this.P) {
                i = this.O;
                f = 97.0f;
            } else {
                i = this.N;
                f = 54.0f;
            }
            int M = cn.M(f) + i;
            this.x.setColor(d7c.u0(d7c.oe, z6cVar));
            int M2 = cn.M(12.0f);
            if (this.U != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.U.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(d7c.u0(d7c.Yd, z6cVar));
            StaticLayout staticLayout = this.U;
            int M3 = cn.M(2.0f) + M2 + (staticLayout == null ? 0 : staticLayout.getHeight());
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
            canvas.drawRoundRect(cn.M(8.0f) + (this.Q ? 0 : this.c), cn.M(2.0f), (getWidth() - (this.Q ? this.c : 0)) - cn.M(8.0f), cn.M(this.P ? 104.0f : 64.0f), cn.M(8.0f), cn.M(8.0f), this.s);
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
        this.J.g(i6, i5, i3 - i, cn.M(this.P ? 106.0f : 66.0f));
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
        setMeasuredDimension(size, cn.M(this.P ? 106.0f : 66.0f) + this.J.h(i4, i3, size));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Object[] objArr;
        qh7 qh7Var;
        if (motionEvent.getX() >= this.O && motionEvent.getX() <= getWidth() - cn.M(12.0f) && motionEvent.getY() >= cn.M(10.0f)) {
            if (motionEvent.getY() <= cn.M(this.P ? 96.0f : 54.0f)) {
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
                            vy9 vy9Var = this.W;
                            if (vy9Var != null) {
                                mn0 mn0Var = this.a;
                                az9 az9Var = vy9Var.a;
                                d0a d0aVar = (d0a) az9Var.k4.remove(mn0Var.g);
                                if (d0aVar != null) {
                                    d0aVar.b();
                                }
                                ox9 ox9Var = az9Var.U3;
                                if (ox9Var != null) {
                                    ox9Var.d();
                                }
                                az9Var.w3.remove(mn0Var);
                                az9Var.j3.O(true);
                                ox9 ox9Var2 = az9Var.U3;
                                if (ox9Var2 != null) {
                                    ox9Var2.h();
                                }
                                az9Var.s3.onContentChanged();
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
                                if (activity != null && (qh7Var = this.a0) != null) {
                                    cn.v2(qh7Var, activity, this.r, false);
                                }
                            } else {
                                RadialProgress2 radialProgress2 = this.H;
                                int i = this.n;
                                if (b == 1 && j() != null) {
                                    vy9 vy9Var2 = this.W;
                                    qh7 qh7Var2 = vy9Var2 != null ? vy9Var2.a.t3 : null;
                                    mk4 I = mk4.I(i);
                                    TLRPC.Document j = j();
                                    if (qh7Var2 == null) {
                                        qh7Var2 = this.a0;
                                    }
                                    I.a0(j, qh7Var2, 1, 1);
                                    this.T = (byte) 2;
                                    radialProgress2.setIcon(3, true, true);
                                } else if (this.T == 2 && j() != null) {
                                    mk4.I(i).g(j());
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

    @Override // w6c
    public final void updateColors() {
        this.s.setColor(d7c.u0(d7c.fg, this.r));
        vv9 vv9Var = this.J;
        if (vv9Var != null) {
            vv9Var.a();
        }
    }

    @Override // ex3
    public final void n(long j, long j2) {
    }
}
