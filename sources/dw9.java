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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class dw9 extends gv9 implements ypd, god, qv9, zw3 {
    public final RadialProgress2 H;
    public final ImageReceiver I;
    public final pv9 J;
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
    public py9 W;
    public hh7 a0;
    public TLRPC.Document b0;
    public int c0;
    public boolean d0;
    public int e0;
    public final int n;
    public final bqd r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public dw9(int i, bqd bqdVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = an.M(10.0f);
        this.L = M;
        int M2 = an.M(44.0f);
        this.M = M2;
        this.N = an.M(16.0f);
        this.O = an.M(16.0f);
        this.c0 = -1;
        this.e0 = hrd.b;
        this.n = i;
        this.r = bqdVar;
        setWillNotDraw(false);
        setMinimumHeight(an.M(66.0f));
        this.K = bx3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, bqdVar);
        this.H = radialProgress2;
        radialProgress2.setCircleRadius(an.M(24.0f));
        int i2 = this.N;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.p0(an.M(6.0f));
        pv9 pv9Var = new pv9(context, bqdVar, new zk8(this, (byte) 13));
        this.J = pv9Var;
        addView(pv9Var.a, hyg.e(-2, -2, 51));
        updateColors();
    }

    @Override // zw3
    public final void F(boolean z) {
        m(true);
    }

    @Override // zw3
    public final void S(String str) {
        this.H.n(true, 1.0f);
        m(true);
    }

    @Override // qv9
    public final boolean a(int i, int i2) {
        return this.J.f(i, i2);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.fg));
    }

    @Override // qv9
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
        int i3 = hrd.b;
        if (i2 != i3) {
            this.e0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.H;
                bqd bqdVar = this.r;
                if (radialProgress2 != null && (i = this.c0) >= 0) {
                    radialProgress2.d = fqd.u0(i, bqdVar);
                }
                if (this.d0 && (getBackground() instanceof cx9)) {
                    ((cx9) getBackground()).a(fqd.u0(fqd.X5, bqdVar));
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override // gv9
    public final void e(int i) {
        int M = an.M(16.0f);
        if (this.Q) {
            i = 0;
        }
        int i2 = M + i;
        this.O = i2;
        if (this.P) {
            i2 += an.M(21.0f);
        }
        this.N = i2;
        int M2 = this.P ? an.M(31.0f) : this.L;
        int i3 = this.N;
        int i4 = this.M;
        this.H.o(i3, M2, i3 + i4, i4 + M2);
        requestLayout();
    }

    @Override // god
    public final void g(ArrayList arrayList) {
        this.J.e(arrayList);
    }

    @Override // qv9
    public jw9 getCaptionEditText() {
        return this.J.a;
    }

    @Override // zw3
    public int getObserverTag() {
        return this.K;
    }

    @Override // qv9
    public jn0 getRow() {
        return this.a;
    }

    public final void h(TLRPC.Document document) {
        String str;
        ed7 ed7Var;
        jn0 jn0Var = this.a;
        String str2 = (jn0Var == null || (ed7Var = jn0Var.g) == null) ? null : ed7Var.e;
        File file = TextUtils.isEmpty(str2) ? null : new File(str2);
        String lowerCase = (document == null || (str = document.mime_type) == null) ? "" : str.toLowerCase();
        boolean z = k() && file != null && file.exists() && (lowerCase.startsWith("image/") || lowerCase.equals("video/mp4"));
        boolean i3 = hh7.i3(document);
        this.P = z || i3;
        int M = an.M(16.0f) + (this.Q ? 0 : this.c);
        this.O = M;
        if (this.P) {
            M += an.M(21.0f);
        }
        this.N = M;
        int M2 = this.P ? an.M(31.0f) : this.L;
        int i = this.N;
        int i2 = this.M;
        this.H.o(i, M2, i + i2, i2 + M2);
        ImageReceiver imageReceiver = this.I;
        if (z) {
            imageReceiver.h0(this.O, an.M(10.0f), an.M(86.0f), an.M(86.0f));
            imageReceiver.c0(mz5.g(str2), "86_86", null, null, document, 1);
            return;
        }
        if (!i3) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize y = gk4.y(document.thumbs, q28.q5, false, null, true);
        py9 py9Var = this.W;
        hh7 hh7Var = py9Var == null ? null : py9Var.a.t3;
        imageReceiver.h0(this.O, an.M(10.0f), an.M(86.0f), an.M(86.0f));
        mz5 c = y != null ? mz5.c(y, document) : null;
        BitmapDrawable i4 = lz5.i(document.thumbs);
        if (hh7Var == null) {
            hh7Var = this.a0;
        }
        imageReceiver.c0(c, "86_86", i4, null, hh7Var, 1);
    }

    @Override // zw3
    public final void i(long j, long j2) {
        this.H.n(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
    }

    public final TLRPC.Document j() {
        ed7 ed7Var;
        jn0 jn0Var = this.a;
        if (jn0Var == null || (ed7Var = jn0Var.g) == null) {
            return null;
        }
        return ed7Var.h;
    }

    public final boolean k() {
        ed7 ed7Var;
        jn0 jn0Var = this.a;
        return (jn0Var == null || (ed7Var = jn0Var.g) == null || !ed7Var.a()) ? false : true;
    }

    public final void l() {
        int i;
        float f;
        ed7 ed7Var;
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
        int max = Math.max(an.M(40.0f), (((getMeasuredWidth() > 0 ? getMeasuredWidth() : an.q.x) - (an.M(f) + i)) - an.M(16.0f)) - (this.Q ? this.c : 0));
        float M = an.M(15.0f);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(M);
        textPaint.setTypeface(an.o());
        float M2 = an.M(13.0f);
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(M2);
        String D = gk4.D(j);
        if (TextUtils.isEmpty(D) && (ed7Var = this.a.g) != null && !TextUtils.isEmpty(ed7Var.e)) {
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
            ed7 ed7Var2 = this.a.g;
            j2 = (ed7Var2 == null || TextUtils.isEmpty(ed7Var2.e)) ? 0L : new File(this.a.g.e).length();
        }
        this.V = new StaticLayout(an.j0(j2, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007a, code lost:
    
        if (r6.exists() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(boolean z) {
        File M;
        ed7 ed7Var;
        boolean z2 = this.P;
        bqd bqdVar = this.r;
        RadialProgress2 radialProgress2 = this.H;
        if (z2) {
            radialProgress2.f(fqd.We, fqd.Xe, fqd.Ye, fqd.Ze);
            int i = fqd.Sd;
            this.c0 = i;
            radialProgress2.d = fqd.u0(i, bqdVar);
        } else {
            radialProgress2.f(fqd.Te, fqd.Ue, fqd.fd, fqd.gd);
            int i2 = fqd.me;
            this.c0 = i2;
            radialProgress2.d = fqd.u0(i2, bqdVar);
        }
        boolean k = k();
        int i3 = this.n;
        if (k) {
            bx3.q(i3).v(this);
            radialProgress2.n(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            return;
        }
        String t = gk4.t(null, j());
        jn0 jn0Var = this.a;
        if (jn0Var != null && (ed7Var = jn0Var.g) != null && !TextUtils.isEmpty(ed7Var.e)) {
            M = new File(this.a.g.e);
        }
        if (j() == null) {
            M = null;
        } else {
            gk4.I(i3);
            M = gk4.M(j(), null, false, true);
            if (M == null || !M.exists()) {
                gk4.I(i3);
                M = gk4.M(j(), null, true, true);
            }
        }
        if (M != null && M.exists()) {
            bx3.q(i3).v(this);
            this.T = (byte) 0;
            radialProgress2.setIcon(this.P ? 4 : 5, false, z);
        } else {
            if (TextUtils.isEmpty(t)) {
                return;
            }
            bx3.q(i3).a(t, null, this);
            if (!gk4.I(i3).V(t)) {
                this.T = (byte) 1;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            } else {
                this.T = (byte) 2;
                Float s = lz5.z().s(t);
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
        bx3.q(this.n).v(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        hod textSelectionHelper;
        if (j() != null) {
            boolean z = this.P;
            bqd bqdVar = this.r;
            if (z && !this.I.g(canvas)) {
                int u0 = fqd.u0(fqd.re, bqdVar);
                Paint paint = this.w;
                paint.setColor(u0);
                canvas.drawRoundRect(this.O, an.M(10.0f), an.M(86.0f) + this.O, an.M(96.0f), an.M(6.0f), an.M(6.0f), paint);
            }
            this.H.draw(canvas);
            if (this.P) {
                i = this.O;
                f = 97.0f;
            } else {
                i = this.N;
                f = 54.0f;
            }
            int M = an.M(f) + i;
            this.x.setColor(fqd.u0(fqd.oe, bqdVar));
            int M2 = an.M(12.0f);
            if (this.U != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.U.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(fqd.u0(fqd.Yd, bqdVar));
            StaticLayout staticLayout = this.U;
            int M3 = an.M(2.0f) + M2 + (staticLayout == null ? 0 : staticLayout.getHeight());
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
            canvas.drawRoundRect(an.M(8.0f) + (this.Q ? 0 : this.c), an.M(2.0f), (getWidth() - (this.Q ? this.c : 0)) - an.M(8.0f), an.M(this.P ? 104.0f : 64.0f), an.M(8.0f), an.M(8.0f), this.s);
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
        this.J.g(i6, i5, i3 - i, an.M(this.P ? 106.0f : 66.0f));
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
        setMeasuredDimension(size, an.M(this.P ? 106.0f : 66.0f) + this.J.h(i4, i3, size));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Object[] objArr;
        hh7 hh7Var;
        if (motionEvent.getX() >= this.O && motionEvent.getX() <= getWidth() - an.M(12.0f) && motionEvent.getY() >= an.M(10.0f)) {
            if (motionEvent.getY() <= an.M(this.P ? 96.0f : 54.0f)) {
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
                            py9 py9Var = this.W;
                            if (py9Var != null) {
                                jn0 jn0Var = this.a;
                                uy9 uy9Var = py9Var.a;
                                yz9 yz9Var = (yz9) uy9Var.k4.remove(jn0Var.g);
                                if (yz9Var != null) {
                                    yz9Var.b();
                                }
                                jx9 jx9Var = uy9Var.U3;
                                if (jx9Var != null) {
                                    jx9Var.d();
                                }
                                uy9Var.w3.remove(jn0Var);
                                uy9Var.j3.O(true);
                                jx9 jx9Var2 = uy9Var.U3;
                                if (jx9Var2 != null) {
                                    jx9Var2.h();
                                }
                                uy9Var.s3.onContentChanged();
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
                                if (activity != null && (hh7Var = this.a0) != null) {
                                    an.v2(hh7Var, activity, this.r, false);
                                }
                            } else {
                                RadialProgress2 radialProgress2 = this.H;
                                int i = this.n;
                                if (b == 1 && j() != null) {
                                    py9 py9Var2 = this.W;
                                    hh7 hh7Var2 = py9Var2 != null ? py9Var2.a.t3 : null;
                                    gk4 I = gk4.I(i);
                                    TLRPC.Document j = j();
                                    if (hh7Var2 == null) {
                                        hh7Var2 = this.a0;
                                    }
                                    I.a0(j, hh7Var2, 1, 1);
                                    this.T = (byte) 2;
                                    radialProgress2.setIcon(3, true, true);
                                } else if (this.T == 2 && j() != null) {
                                    gk4.I(i).g(j());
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

    @Override // ypd
    public final void updateColors() {
        this.s.setColor(fqd.u0(fqd.fg, this.r));
        pv9 pv9Var = this.J;
        if (pv9Var != null) {
            pv9Var.a();
        }
    }

    @Override // zw3
    public final void n(long j, long j2) {
    }
}
