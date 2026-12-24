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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class qq9 extends sp9 implements h0c, pyb, cq9, mt3 {
    public final RadialProgress2 E;
    public final ImageReceiver F;
    public final bq9 G;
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
    public ct9 T;
    public fc7 U;
    public TLRPC.Document V;
    public int W;
    public boolean a0;
    public int b0;
    public final int n;
    public final k0c r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public qq9(int i, k0c k0cVar, Context context) {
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
        this.b0 = r1c.b;
        this.n = i;
        this.r = k0cVar;
        setWillNotDraw(false);
        setMinimumHeight(bm.M(66.0f));
        this.H = ot3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, k0cVar);
        this.E = radialProgress2;
        radialProgress2.setCircleRadius(bm.M(24.0f));
        int i2 = this.K;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.F = imageReceiver;
        imageReceiver.z1 = true;
        imageReceiver.o0(bm.M(6.0f));
        bq9 bq9Var = new bq9(context, k0cVar, new oq9(this, (byte) 0));
        this.G = bq9Var;
        addView(bq9Var.a, o6f.e(-2, -2, 51));
        updateColors();
    }

    @Override // mt3
    public final void C(boolean z) {
        n(true);
    }

    @Override // mt3
    public final void N(String str) {
        this.E.n(true, 1.0f);
        n(true);
    }

    @Override // cq9
    public final boolean a(int i, int i2) {
        return this.G.f(i, i2);
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.fg));
    }

    @Override // cq9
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
        int i3 = r1c.b;
        if (i2 != i3) {
            this.b0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.E;
                k0c k0cVar = this.r;
                if (radialProgress2 != null && (i = this.W) >= 0) {
                    radialProgress2.d = p0c.u0(i, k0cVar);
                }
                if (this.a0 && (getBackground() instanceof pr9)) {
                    ((pr9) getBackground()).a(p0c.u0(p0c.X5, k0cVar));
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override // sp9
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
        this.E.o(i3, M2, i3 + i4, i4 + M2);
        requestLayout();
    }

    public final void g(TLRPC.Document document) {
        String str;
        a87 a87Var;
        vl0 vl0Var = this.a;
        String str2 = (vl0Var == null || (a87Var = vl0Var.g) == null) ? null : a87Var.e;
        File file = TextUtils.isEmpty(str2) ? null : new File(str2);
        String lowerCase = (document == null || (str = document.mime_type) == null) ? "" : str.toLowerCase();
        boolean z = k() && file != null && file.exists() && (lowerCase.startsWith("image/") || lowerCase.equals("video/mp4"));
        boolean g3 = fc7.g3(document);
        this.M = z || g3;
        int M = bm.M(16.0f) + (this.N ? 0 : this.c);
        this.L = M;
        if (this.M) {
            M += bm.M(21.0f);
        }
        this.K = M;
        int M2 = this.M ? bm.M(31.0f) : this.I;
        int i = this.K;
        int i2 = this.J;
        this.E.o(i, M2, i + i2, i2 + M2);
        ImageReceiver imageReceiver = this.F;
        if (z) {
            imageReceiver.g0(this.L, bm.M(10.0f), bm.M(86.0f), bm.M(86.0f));
            imageReceiver.b0(gu5.g(str2), "86_86", null, null, document, 1);
            return;
        }
        if (!g3) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize y = uf4.y(document.thumbs, xw7.q5, false, null, true);
        ct9 ct9Var = this.T;
        fc7 fc7Var = ct9Var == null ? null : ct9Var.a.q3;
        imageReceiver.g0(this.L, bm.M(10.0f), bm.M(86.0f), bm.M(86.0f));
        gu5 c = y != null ? gu5.c(y, document) : null;
        BitmapDrawable i3 = fu5.i(document.thumbs);
        if (fc7Var == null) {
            fc7Var = this.U;
        }
        imageReceiver.b0(c, "86_86", i3, null, fc7Var, 1);
    }

    @Override // cq9
    public wq9 getCaptionEditText() {
        return this.G.a;
    }

    @Override // mt3
    public int getObserverTag() {
        return this.H;
    }

    @Override // cq9
    public vl0 getRow() {
        return this.a;
    }

    @Override // mt3
    public final void h(long j, long j2) {
        this.E.n(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
    }

    public final TLRPC.Document i() {
        a87 a87Var;
        vl0 vl0Var = this.a;
        if (vl0Var == null || (a87Var = vl0Var.g) == null) {
            return null;
        }
        return a87Var.h;
    }

    @Override // pyb
    public final void j(ArrayList arrayList) {
        this.G.e(arrayList);
    }

    public final boolean k() {
        a87 a87Var;
        vl0 vl0Var = this.a;
        return (vl0Var == null || (a87Var = vl0Var.g) == null || !a87Var.a()) ? false : true;
    }

    public final void l() {
        int i;
        float f;
        a87 a87Var;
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
        String D = uf4.D(i2);
        if (TextUtils.isEmpty(D) && (a87Var = this.a.g) != null && !TextUtils.isEmpty(a87Var.e)) {
            D = new File(this.a.g.e).getName();
        }
        if (D == null) {
            D = "";
        }
        CharSequence ellipsize = TextUtils.ellipsize(D, textPaint, max, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.R = new StaticLayout(ellipsize, textPaint, max, alignment, 1.0f, 0.0f, false);
        long j = i2.size;
        if (j <= 0) {
            a87 a87Var2 = this.a.g;
            j = (a87Var2 == null || TextUtils.isEmpty(a87Var2.e)) ? 0L : new File(this.a.g.e).length();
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
        File M;
        a87 a87Var;
        boolean z2 = this.M;
        k0c k0cVar = this.r;
        RadialProgress2 radialProgress2 = this.E;
        if (z2) {
            radialProgress2.f(p0c.We, p0c.Xe, p0c.Ye, p0c.Ze);
            int i = p0c.Sd;
            this.W = i;
            radialProgress2.d = p0c.u0(i, k0cVar);
        } else {
            radialProgress2.f(p0c.Te, p0c.Ue, p0c.fd, p0c.gd);
            int i2 = p0c.me;
            this.W = i2;
            radialProgress2.d = p0c.u0(i2, k0cVar);
        }
        boolean k = k();
        int i3 = this.n;
        if (k) {
            ot3.q(i3).v(this);
            radialProgress2.n(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            return;
        }
        String t = uf4.t(null, i());
        vl0 vl0Var = this.a;
        if (vl0Var != null && (a87Var = vl0Var.g) != null && !TextUtils.isEmpty(a87Var.e)) {
            M = new File(this.a.g.e);
        }
        if (i() == null) {
            M = null;
        } else {
            uf4.I(i3);
            M = uf4.M(i(), null, false, true);
            if (M == null || !M.exists()) {
                uf4.I(i3);
                M = uf4.M(i(), null, true, true);
            }
        }
        if (M != null && M.exists()) {
            ot3.q(i3).v(this);
            this.Q = (byte) 0;
            radialProgress2.setIcon(this.M ? 4 : 5, false, z);
        } else {
            if (TextUtils.isEmpty(t)) {
                return;
            }
            ot3.q(i3).a(t, null, this);
            if (!uf4.I(i3).V(t)) {
                this.Q = (byte) 1;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            } else {
                this.Q = (byte) 2;
                Float s = fu5.z().s(t);
                radialProgress2.n(z, s != null ? s.floatValue() : 0.0f);
                radialProgress2.setIcon(3, true, z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.O = true;
        this.E.l(this);
        this.F.H();
        n(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.O = false;
        this.F.J();
        ot3.q(this.n).v(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        qyb textSelectionHelper;
        if (i() != null) {
            boolean z = this.M;
            k0c k0cVar = this.r;
            if (z && !this.F.g(canvas)) {
                int u0 = p0c.u0(p0c.re, k0cVar);
                Paint paint = this.w;
                paint.setColor(u0);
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
            this.x.setColor(p0c.u0(p0c.oe, k0cVar));
            int M2 = bm.M(12.0f);
            if (this.R != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.R.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(p0c.u0(p0c.Yd, k0cVar));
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
            int U = RecyclerView.U(this);
            if (U <= textSelectionHelper.p0 || U > textSelectionHelper.s0) {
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
        fc7 fc7Var;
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
                            ct9 ct9Var = this.T;
                            if (ct9Var != null) {
                                vl0 vl0Var = this.a;
                                ht9 ht9Var = ct9Var.a;
                                ku9 ku9Var = (ku9) ht9Var.h4.remove(vl0Var.g);
                                if (ku9Var != null) {
                                    ku9Var.b();
                                }
                                wr9 wr9Var = ht9Var.R3;
                                if (wr9Var != null) {
                                    wr9Var.d();
                                }
                                ht9Var.t3.remove(vl0Var);
                                ht9Var.g3.O(true);
                                wr9 wr9Var2 = ht9Var.R3;
                                if (wr9Var2 != null) {
                                    wr9Var2.h();
                                }
                                ht9Var.p3.onContentChanged();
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
                                if (activity != null && (fc7Var = this.U) != null) {
                                    bm.v2(fc7Var, activity, this.r, false);
                                }
                            } else {
                                RadialProgress2 radialProgress2 = this.E;
                                int i = this.n;
                                if (b == 1 && i() != null) {
                                    ct9 ct9Var2 = this.T;
                                    fc7 fc7Var2 = ct9Var2 != null ? ct9Var2.a.q3 : null;
                                    uf4 I = uf4.I(i);
                                    TLRPC.Document i2 = i();
                                    if (fc7Var2 == null) {
                                        fc7Var2 = this.U;
                                    }
                                    I.a0(i2, fc7Var2, 1, 1);
                                    this.Q = (byte) 2;
                                    radialProgress2.setIcon(3, true, true);
                                } else if (this.Q == 2 && i() != null) {
                                    uf4.I(i).g(i());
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

    @Override // h0c
    public final void updateColors() {
        this.s.setColor(p0c.u0(p0c.fg, this.r));
        bq9 bq9Var = this.G;
        if (bq9Var != null) {
            bq9Var.a();
        }
    }

    @Override // mt3
    public final void m(long j, long j2) {
    }
}
