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
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fg9 extends lf9 implements xue, ete, tf9, ar3 {
    public final RadialProgress2 H;
    public final ImageReceiver I;
    public final mi4 J;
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
    public ki9 W;
    public n57 a0;
    public dsb b0;
    public int c0;
    public boolean d0;
    public int e0;
    public final int n;
    public final ave r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public fg9(int i, ave aveVar, Context context) {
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
        this.e0 = fwe.b;
        this.n = i;
        this.r = aveVar;
        setWillNotDraw(false);
        setMinimumHeight(pm.M(66.0f));
        this.K = cr3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, aveVar);
        this.H = radialProgress2;
        radialProgress2.setCircleRadius(pm.M(24.0f));
        int i2 = this.N;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.o0(pm.M(6.0f));
        mi4 mi4Var = new mi4(context, aveVar, new i88(this, (byte) 15));
        this.J = mi4Var;
        addView((kg9) mi4Var.c, f2i.e(-2, -2, 51));
        updateColors();
    }

    @Override // ar3
    public final void F(boolean z) {
        m(true);
    }

    @Override // ar3
    public final void T(String str) {
        this.H.n(true, 1.0f);
        m(true);
    }

    @Override // tf9
    public final boolean a(int i, int i2) {
        return this.J.Q(i, i2);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.fg));
    }

    @Override // tf9
    public final void b() {
        this.J.c0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.J.w(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        int i2 = this.e0;
        int i3 = fwe.b;
        if (i2 != i3) {
            this.e0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.H;
                ave aveVar = this.r;
                if (radialProgress2 != null && (i = this.c0) >= 0) {
                    radialProgress2.d = eve.u0(i, aveVar);
                }
                if (this.d0 && (getBackground() instanceof zg9)) {
                    ((zg9) getBackground()).a(eve.u0(eve.X5, aveVar));
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override // lf9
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

    @Override // ar3
    public final void f(long j, long j2) {
        this.H.n(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
    }

    @Override // tf9
    public kg9 getCaptionEditText() {
        return (kg9) this.J.c;
    }

    @Override // ar3
    public int getObserverTag() {
        return this.K;
    }

    @Override // tf9
    public em0 getRow() {
        return this.a;
    }

    public final void h(dsb dsbVar) {
        String str;
        x17 x17Var;
        em0 em0Var = this.a;
        String str2 = (em0Var == null || (x17Var = em0Var.g) == null) ? null : x17Var.e;
        File file = TextUtils.isEmpty(str2) ? null : new File(str2);
        String lowerCase = (dsbVar == null || (str = dsbVar.mime_type) == null) ? "" : str.toLowerCase();
        boolean z = k() && file != null && file.exists() && (lowerCase.startsWith("image/") || lowerCase.equals("video/mp4"));
        boolean k3 = n57.k3(dsbVar);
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
            imageReceiver.b0(vo5.g(str2), "86_86", null, null, dsbVar, 1);
            return;
        }
        if (!k3) {
            imageReceiver.f();
            return;
        }
        qnc y = sc4.y(dsbVar.thumbs, jq7.q5, false, null, true);
        ki9 ki9Var = this.W;
        n57 n57Var = ki9Var == null ? null : ki9Var.a.t3;
        imageReceiver.g0(this.O, pm.M(10.0f), pm.M(86.0f), pm.M(86.0f));
        vo5 c = y != null ? vo5.c(y, dsbVar) : null;
        BitmapDrawable i3 = uo5.i(dsbVar.thumbs);
        if (n57Var == null) {
            n57Var = this.a0;
        }
        imageReceiver.b0(c, "86_86", i3, null, n57Var, 1);
    }

    @Override // ete
    public final void i(ArrayList arrayList) {
        this.J.B(arrayList);
    }

    public final dsb j() {
        x17 x17Var;
        em0 em0Var = this.a;
        if (em0Var == null || (x17Var = em0Var.g) == null) {
            return null;
        }
        return x17Var.h;
    }

    public final boolean k() {
        x17 x17Var;
        em0 em0Var = this.a;
        return (em0Var == null || (x17Var = em0Var.g) == null || !x17Var.a()) ? false : true;
    }

    public final void l() {
        int i;
        float f;
        x17 x17Var;
        dsb j = j();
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
        String D = sc4.D(j);
        if (TextUtils.isEmpty(D) && (x17Var = this.a.g) != null && !TextUtils.isEmpty(x17Var.e)) {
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
            x17 x17Var2 = this.a.g;
            j2 = (x17Var2 == null || TextUtils.isEmpty(x17Var2.e)) ? 0L : new File(this.a.g.e).length();
        }
        this.V = new StaticLayout(pm.j0(j2, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007a, code lost:
    
        if (r6.exists() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(boolean z) {
        File M;
        x17 x17Var;
        boolean z2 = this.P;
        ave aveVar = this.r;
        RadialProgress2 radialProgress2 = this.H;
        if (z2) {
            radialProgress2.f(eve.We, eve.Xe, eve.Ye, eve.Ze);
            int i = eve.Sd;
            this.c0 = i;
            radialProgress2.d = eve.u0(i, aveVar);
        } else {
            radialProgress2.f(eve.Te, eve.Ue, eve.fd, eve.gd);
            int i2 = eve.me;
            this.c0 = i2;
            radialProgress2.d = eve.u0(i2, aveVar);
        }
        boolean k = k();
        int i3 = this.n;
        if (k) {
            cr3.q(i3).v(this);
            radialProgress2.n(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            return;
        }
        String t = sc4.t(null, j());
        em0 em0Var = this.a;
        if (em0Var != null && (x17Var = em0Var.g) != null && !TextUtils.isEmpty(x17Var.e)) {
            M = new File(this.a.g.e);
        }
        if (j() == null) {
            M = null;
        } else {
            sc4.I(i3);
            M = sc4.M(j(), null, false, true);
            if (M == null || !M.exists()) {
                sc4.I(i3);
                M = sc4.M(j(), null, true, true);
            }
        }
        if (M != null && M.exists()) {
            cr3.q(i3).v(this);
            this.T = (byte) 0;
            radialProgress2.setIcon(this.P ? 4 : 5, false, z);
        } else {
            if (TextUtils.isEmpty(t)) {
                return;
            }
            cr3.q(i3).a(t, null, this);
            if (!sc4.I(i3).V(t)) {
                this.T = (byte) 1;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            } else {
                this.T = (byte) 2;
                Float s = uo5.z().s(t);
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
        cr3.q(this.n).v(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        fte textSelectionHelper;
        if (j() != null) {
            boolean z = this.P;
            ave aveVar = this.r;
            if (z && !this.I.g(canvas)) {
                int u0 = eve.u0(eve.re, aveVar);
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
            this.x.setColor(eve.u0(eve.oe, aveVar));
            int M2 = pm.M(12.0f);
            if (this.U != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.U.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(eve.u0(eve.Yd, aveVar));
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
        this.J.R(i6, i5, i3 - i, pm.M(this.P ? 106.0f : 66.0f));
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
        setMeasuredDimension(size, pm.M(this.P ? 106.0f : 66.0f) + this.J.T(i4, i3, size));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Object[] objArr;
        n57 n57Var;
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
                            ki9 ki9Var = this.W;
                            if (ki9Var != null) {
                                em0 em0Var = this.a;
                                ni9 ni9Var = ki9Var.a;
                                oj9 oj9Var = (oj9) ni9Var.k4.remove(em0Var.g);
                                if (oj9Var != null) {
                                    oj9Var.b();
                                }
                                gh9 gh9Var = ni9Var.U3;
                                if (gh9Var != null) {
                                    gh9Var.d();
                                }
                                ni9Var.w3.remove(em0Var);
                                ni9Var.j3.O(true);
                                gh9 gh9Var2 = ni9Var.U3;
                                if (gh9Var2 != null) {
                                    gh9Var2.h();
                                }
                                ni9Var.s3.onContentChanged();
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
                                if (activity != null && (n57Var = this.a0) != null) {
                                    pm.v2(n57Var, activity, this.r, false);
                                }
                            } else {
                                RadialProgress2 radialProgress2 = this.H;
                                int i = this.n;
                                if (b == 1 && j() != null) {
                                    ki9 ki9Var2 = this.W;
                                    n57 n57Var2 = ki9Var2 != null ? ki9Var2.a.t3 : null;
                                    sc4 I = sc4.I(i);
                                    dsb j = j();
                                    if (n57Var2 == null) {
                                        n57Var2 = this.a0;
                                    }
                                    I.a0(j, n57Var2, 1, 1);
                                    this.T = (byte) 2;
                                    radialProgress2.setIcon(3, true, true);
                                } else if (this.T == 2 && j() != null) {
                                    sc4.I(i).g(j());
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

    @Override // xue
    public final void updateColors() {
        this.s.setColor(eve.u0(eve.fg, this.r));
        mi4 mi4Var = this.J;
        if (mi4Var != null) {
            mi4Var.d();
        }
    }

    @Override // ar3
    public final void o(long j, long j2) {
    }
}
