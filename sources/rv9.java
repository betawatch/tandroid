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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class rv9 extends uu9 implements c6c, j4c, ev9, zv3 {
    public final RadialProgress2 H;
    public final ImageReceiver I;
    public final dv9 J;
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
    public fy9 W;
    public ug7 a0;
    public TLRPC.Document b0;
    public int c0;
    public boolean d0;
    public int e0;
    public final int n;
    public final f6c r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public rv9(int i, f6c f6cVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = cm.M(10.0f);
        this.L = M;
        int M2 = cm.M(44.0f);
        this.M = M2;
        this.N = cm.M(16.0f);
        this.O = cm.M(16.0f);
        this.c0 = -1;
        this.e0 = m7c.b;
        this.n = i;
        this.r = f6cVar;
        setWillNotDraw(false);
        setMinimumHeight(cm.M(66.0f));
        this.K = bw3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, f6cVar);
        this.H = radialProgress2;
        radialProgress2.setCircleRadius(cm.M(24.0f));
        int i2 = this.N;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.p0(cm.M(6.0f));
        dv9 dv9Var = new dv9(context, f6cVar, new d99(this, (byte) 5));
        this.J = dv9Var;
        addView(dv9Var.a, zdf.e(-2, -2, 51));
        updateColors();
    }

    @Override // zv3
    public final void F(boolean z) {
        m(true);
    }

    @Override // zv3
    public final void S(String str) {
        this.H.n(true, 1.0f);
        m(true);
    }

    @Override // ev9
    public final boolean a(int i, int i2) {
        return this.J.f(i, i2);
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.fg));
    }

    @Override // ev9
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
        int i3 = m7c.b;
        if (i2 != i3) {
            this.e0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.H;
                f6c f6cVar = this.r;
                if (radialProgress2 != null && (i = this.c0) >= 0) {
                    radialProgress2.d = j6c.u0(i, f6cVar);
                }
                if (this.d0 && (getBackground() instanceof qw9)) {
                    ((qw9) getBackground()).a(j6c.u0(j6c.X5, f6cVar));
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override // uu9
    public final void e(int i) {
        int M = cm.M(16.0f);
        if (this.Q) {
            i = 0;
        }
        int i2 = M + i;
        this.O = i2;
        if (this.P) {
            i2 += cm.M(21.0f);
        }
        this.N = i2;
        int M2 = this.P ? cm.M(31.0f) : this.L;
        int i3 = this.N;
        int i4 = this.M;
        this.H.o(i3, M2, i3 + i4, i4 + M2);
        requestLayout();
    }

    public final void g(TLRPC.Document document) {
        String str;
        nc7 nc7Var;
        mm0 mm0Var = this.a;
        String str2 = (mm0Var == null || (nc7Var = mm0Var.g) == null) ? null : nc7Var.e;
        File file = TextUtils.isEmpty(str2) ? null : new File(str2);
        String lowerCase = (document == null || (str = document.mime_type) == null) ? "" : str.toLowerCase();
        boolean z = k() && file != null && file.exists() && (lowerCase.startsWith("image/") || lowerCase.equals("video/mp4"));
        boolean b3 = ug7.b3(document);
        this.P = z || b3;
        int M = cm.M(16.0f) + (this.Q ? 0 : this.c);
        this.O = M;
        if (this.P) {
            M += cm.M(21.0f);
        }
        this.N = M;
        int M2 = this.P ? cm.M(31.0f) : this.L;
        int i = this.N;
        int i2 = this.M;
        this.H.o(i, M2, i + i2, i2 + M2);
        ImageReceiver imageReceiver = this.I;
        if (z) {
            imageReceiver.h0(this.O, cm.M(10.0f), cm.M(86.0f), cm.M(86.0f));
            imageReceiver.c0(qy5.g(str2), "86_86", null, null, document, 1);
            return;
        }
        if (!b3) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = kj4.x(document.thumbs, v18.q5, false, null, true);
        fy9 fy9Var = this.W;
        ug7 ug7Var = fy9Var == null ? null : fy9Var.a.u3;
        imageReceiver.h0(this.O, cm.M(10.0f), cm.M(86.0f), cm.M(86.0f));
        qy5 c = x != null ? qy5.c(x, document) : null;
        BitmapDrawable i3 = py5.i(document.thumbs);
        if (ug7Var == null) {
            ug7Var = this.a0;
        }
        imageReceiver.c0(c, "86_86", i3, null, ug7Var, 1);
    }

    @Override // ev9
    public yv9 getCaptionEditText() {
        return this.J.a;
    }

    @Override // zv3
    public int getObserverTag() {
        return this.K;
    }

    @Override // ev9
    public mm0 getRow() {
        return this.a;
    }

    public final TLRPC.Document h() {
        nc7 nc7Var;
        mm0 mm0Var = this.a;
        if (mm0Var == null || (nc7Var = mm0Var.g) == null) {
            return null;
        }
        return nc7Var.h;
    }

    @Override // zv3
    public final void i(long j, long j2) {
        this.H.n(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
    }

    @Override // j4c
    public final void j(ArrayList arrayList) {
        this.J.e(arrayList);
    }

    public final boolean k() {
        nc7 nc7Var;
        mm0 mm0Var = this.a;
        return (mm0Var == null || (nc7Var = mm0Var.g) == null || !nc7Var.a()) ? false : true;
    }

    public final void l() {
        int i;
        float f;
        nc7 nc7Var;
        TLRPC.Document h = h();
        if (h == null) {
            return;
        }
        if (this.P) {
            i = this.O;
            f = 97.0f;
        } else {
            i = this.N;
            f = 54.0f;
        }
        int max = Math.max(cm.M(40.0f), (((getMeasuredWidth() > 0 ? getMeasuredWidth() : cm.q.x) - (cm.M(f) + i)) - cm.M(16.0f)) - (this.Q ? this.c : 0));
        float M = cm.M(15.0f);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(M);
        textPaint.setTypeface(cm.o());
        float M2 = cm.M(13.0f);
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(M2);
        String C = kj4.C(h);
        if (TextUtils.isEmpty(C) && (nc7Var = this.a.g) != null && !TextUtils.isEmpty(nc7Var.e)) {
            C = new File(this.a.g.e).getName();
        }
        if (C == null) {
            C = "";
        }
        CharSequence ellipsize = TextUtils.ellipsize(C, textPaint, max, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.U = new StaticLayout(ellipsize, textPaint, max, alignment, 1.0f, 0.0f, false);
        long j = h.size;
        if (j <= 0) {
            nc7 nc7Var2 = this.a.g;
            j = (nc7Var2 == null || TextUtils.isEmpty(nc7Var2.e)) ? 0L : new File(this.a.g.e).length();
        }
        this.V = new StaticLayout(cm.j0(j, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007a, code lost:
    
        if (r6.exists() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(boolean z) {
        File L;
        nc7 nc7Var;
        boolean z2 = this.P;
        f6c f6cVar = this.r;
        RadialProgress2 radialProgress2 = this.H;
        if (z2) {
            radialProgress2.f(j6c.We, j6c.Xe, j6c.Ye, j6c.Ze);
            int i = j6c.Sd;
            this.c0 = i;
            radialProgress2.d = j6c.u0(i, f6cVar);
        } else {
            radialProgress2.f(j6c.Te, j6c.Ue, j6c.fd, j6c.gd);
            int i2 = j6c.me;
            this.c0 = i2;
            radialProgress2.d = j6c.u0(i2, f6cVar);
        }
        boolean k = k();
        int i3 = this.n;
        if (k) {
            bw3.q(i3).v(this);
            radialProgress2.n(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            return;
        }
        String s = kj4.s(null, h());
        mm0 mm0Var = this.a;
        if (mm0Var != null && (nc7Var = mm0Var.g) != null && !TextUtils.isEmpty(nc7Var.e)) {
            L = new File(this.a.g.e);
        }
        if (h() == null) {
            L = null;
        } else {
            kj4.H(i3);
            L = kj4.L(h(), null, false, true);
            if (L == null || !L.exists()) {
                kj4.H(i3);
                L = kj4.L(h(), null, true, true);
            }
        }
        if (L != null && L.exists()) {
            bw3.q(i3).v(this);
            this.T = (byte) 0;
            radialProgress2.setIcon(this.P ? 4 : 5, false, z);
        } else {
            if (TextUtils.isEmpty(s)) {
                return;
            }
            bw3.q(i3).a(s, null, this);
            if (!kj4.H(i3).U(s)) {
                this.T = (byte) 1;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            } else {
                this.T = (byte) 2;
                Float s2 = py5.z().s(s);
                radialProgress2.n(z, s2 != null ? s2.floatValue() : 0.0f);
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
        bw3.q(this.n).v(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        k4c textSelectionHelper;
        if (h() != null) {
            boolean z = this.P;
            f6c f6cVar = this.r;
            if (z && !this.I.g(canvas)) {
                int u0 = j6c.u0(j6c.re, f6cVar);
                Paint paint = this.w;
                paint.setColor(u0);
                canvas.drawRoundRect(this.O, cm.M(10.0f), cm.M(86.0f) + this.O, cm.M(96.0f), cm.M(6.0f), cm.M(6.0f), paint);
            }
            this.H.draw(canvas);
            if (this.P) {
                i = this.O;
                f = 97.0f;
            } else {
                i = this.N;
                f = 54.0f;
            }
            int M = cm.M(f) + i;
            this.x.setColor(j6c.u0(j6c.oe, f6cVar));
            int M2 = cm.M(12.0f);
            if (this.U != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.U.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(j6c.u0(j6c.Yd, f6cVar));
            StaticLayout staticLayout = this.U;
            int M3 = cm.M(2.0f) + M2 + (staticLayout == null ? 0 : staticLayout.getHeight());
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
            canvas.drawRoundRect(cm.M(8.0f) + (this.Q ? 0 : this.c), cm.M(2.0f), (getWidth() - (this.Q ? this.c : 0)) - cm.M(8.0f), cm.M(this.P ? 104.0f : 64.0f), cm.M(8.0f), cm.M(8.0f), this.s);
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
        this.J.g(i6, i5, i3 - i, cm.M(this.P ? 106.0f : 66.0f));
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
        setMeasuredDimension(size, cm.M(this.P ? 106.0f : 66.0f) + this.J.h(i4, i3, size));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Object[] objArr;
        ug7 ug7Var;
        if (motionEvent.getX() >= this.O && motionEvent.getX() <= getWidth() - cm.M(12.0f) && motionEvent.getY() >= cm.M(10.0f)) {
            if (motionEvent.getY() <= cm.M(this.P ? 96.0f : 54.0f)) {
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
                            fy9 fy9Var = this.W;
                            if (fy9Var != null) {
                                mm0 mm0Var = this.a;
                                ky9 ky9Var = fy9Var.a;
                                nz9 nz9Var = (nz9) ky9Var.l4.remove(mm0Var.g);
                                if (nz9Var != null) {
                                    nz9Var.b();
                                }
                                xw9 xw9Var = ky9Var.V3;
                                if (xw9Var != null) {
                                    xw9Var.d();
                                }
                                ky9Var.x3.remove(mm0Var);
                                ky9Var.k3.O(true);
                                xw9 xw9Var2 = ky9Var.V3;
                                if (xw9Var2 != null) {
                                    xw9Var2.h();
                                }
                                ky9Var.t3.onContentChanged();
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
                                if (activity != null && (ug7Var = this.a0) != null) {
                                    cm.u2(ug7Var, activity, this.r, false);
                                }
                            } else {
                                RadialProgress2 radialProgress2 = this.H;
                                int i = this.n;
                                if (b == 1 && h() != null) {
                                    fy9 fy9Var2 = this.W;
                                    ug7 ug7Var2 = fy9Var2 != null ? fy9Var2.a.u3 : null;
                                    kj4 H = kj4.H(i);
                                    TLRPC.Document h = h();
                                    if (ug7Var2 == null) {
                                        ug7Var2 = this.a0;
                                    }
                                    H.Z(h, ug7Var2, 1, 1);
                                    this.T = (byte) 2;
                                    radialProgress2.setIcon(3, true, true);
                                } else if (this.T == 2 && h() != null) {
                                    kj4.H(i).g(h());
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

    @Override // c6c
    public final void updateColors() {
        this.s.setColor(j6c.u0(j6c.fg, this.r));
        dv9 dv9Var = this.J;
        if (dv9Var != null) {
            dv9Var.a();
        }
    }

    @Override // zv3
    public final void n(long j, long j2) {
    }
}
