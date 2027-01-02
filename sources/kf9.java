// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kf9 extends lf9 implements xue, ete, tf9, fq7, ar3 {
    public final int H;
    public int I;
    public final int J;
    public final int K;
    public boolean L;
    public int M;
    public int N;
    public int O;
    public StaticLayout P;
    public StaticLayout Q;
    public String R;
    public ji9 S;
    public n57 T;
    public dsb U;
    public byte V;
    public boolean W;
    public boolean a0;
    public final mi4 b0;
    public boolean c0;
    public final int n;
    public final ave r;
    public final Paint s;
    public final TextPaint w;
    public final RadialProgress2 x;
    public final hy9 y;

    public kf9(int i, ave aveVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new TextPaint(1);
        this.I = pm.M(16.0f);
        int M = pm.M(10.0f);
        this.J = M;
        int M2 = pm.M(44.0f);
        this.K = M2;
        this.n = i;
        this.r = aveVar;
        setWillNotDraw(false);
        this.H = cr3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, aveVar);
        this.x = radialProgress2;
        radialProgress2.setCircleRadius(pm.M(24.0f));
        int i2 = this.I;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        hy9 hy9Var = new hy9(this);
        this.y = hy9Var;
        hy9Var.h = new dk8(this, (byte) 9);
        setMinimumHeight(pm.M(66.0f));
        mi4 mi4Var = new mi4(context, aveVar, new vm7(this, (byte) 14));
        this.b0 = mi4Var;
        addView((kg9) mi4Var.c, f2i.e(-2, -2, 51));
        updateColors();
    }

    private dsb getDisplayDocument() {
        x17 x17Var;
        em0 em0Var = this.a;
        if (em0Var == null || (x17Var = em0Var.g) == null) {
            return null;
        }
        dsb dsbVar = x17Var.h;
        return dsbVar != null ? dsbVar : x17Var.i;
    }

    private int getIconForCurrentState() {
        if (!l()) {
            byte b = this.V;
            if (b == 1) {
                return 1;
            }
            if (b == 2) {
                return 2;
            }
            if (b != 3) {
                return 0;
            }
        }
        return 3;
    }

    @Override // ar3
    public final void F(boolean z) {
        n(true);
    }

    @Override // ar3
    public final void T(String str) {
        this.x.n(true, 1.0f);
        n(true);
    }

    @Override // tf9
    public final boolean a(int i, int i2) {
        return this.b0.Q(i, i2);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.fg));
    }

    @Override // tf9
    public final void b() {
        this.b0.c0();
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        n57 n57Var;
        n57 n57Var2 = this.T;
        if (n57Var2 == null || i2 != this.n) {
            return;
        }
        if (i == jq7.j2 || i == jq7.h2 || i == jq7.i2) {
            n(true);
            return;
        }
        if (i == jq7.g2) {
            if (n57Var2.j1() != ((Integer) objArr[0]).intValue() || (n57Var = MediaController.x().y0) == null) {
                return;
            }
            n57 n57Var3 = this.T;
            n57Var3.b0 = n57Var.b0;
            n57Var3.i0 = n57Var.i0;
            n57Var3.j0 = n57Var.j0;
            p();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.b0.w(canvas);
    }

    @Override // lf9
    public final void e(int i) {
        int M = pm.M(16.0f);
        if (this.L) {
            i = 0;
        }
        int i2 = M + i;
        this.I = i2;
        int i3 = this.K;
        int i4 = this.J;
        this.x.o(i2, i4, i2 + i3, i3 + i4);
        requestLayout();
        invalidate();
    }

    @Override // ar3
    public final void f(long j, long j2) {
        this.x.n(true, Math.min(1.0f, j2 <= 0 ? 0.0f : j / j2));
        if (this.V != 3) {
            n(true);
        }
    }

    @Override // tf9
    public kg9 getCaptionEditText() {
        return (kg9) this.b0.c;
    }

    @Override // ar3
    public int getObserverTag() {
        return this.H;
    }

    @Override // tf9
    public em0 getRow() {
        return this.a;
    }

    public final gsb h() {
        dsb displayDocument = getDisplayDocument();
        if (displayDocument == null) {
            return null;
        }
        for (int i = 0; i < displayDocument.attributes.size(); i++) {
            if (displayDocument.attributes.get(i) instanceof gsb) {
                return (gsb) displayDocument.attributes.get(i);
            }
        }
        return null;
    }

    @Override // ete
    public final void i(ArrayList arrayList) {
        this.b0.B(arrayList);
    }

    public final void j(em0 em0Var, ji9 ji9Var) {
        x17 x17Var;
        this.a = em0Var;
        this.S = ji9Var;
        if (em0Var != null && em0Var.g == null) {
            em0Var.g = new x17();
        }
        this.L = md6.a0;
        c(em0Var);
        this.b0.e();
        dsb displayDocument = getDisplayDocument();
        if (displayDocument != this.U) {
            this.U = displayDocument;
            this.T = null;
            this.R = null;
            this.Q = null;
        }
        if (k() && this.T == null && displayDocument != null) {
            lgc lgcVar = new lgc();
            lgcVar.out = true;
            lgcVar.id = -Long.valueOf(displayDocument.id).hashCode();
            lgcVar.peer_id = new umc();
            umc umcVar = new umc();
            lgcVar.from_id = umcVar;
            ylc ylcVar = lgcVar.peer_id;
            int i = this.n;
            long e = yhf.h(i).e();
            ylcVar.user_id = e;
            umcVar.user_id = e;
            lgcVar.date = (int) (System.currentTimeMillis() / 1000);
            lgcVar.message = "";
            kec kecVar = new kec();
            lgcVar.media = kecVar;
            kecVar.flags |= 3;
            kecVar.document = displayDocument;
            lgcVar.flags |= 768;
            em0 em0Var2 = this.a;
            if (em0Var2 != null && (x17Var = em0Var2.g) != null && !TextUtils.isEmpty(x17Var.e)) {
                lgcVar.attachPath = this.a.g.e;
            }
            this.T = new n57(i, lgcVar, false, true);
        }
        m();
        if (this.a0) {
            n(false);
        }
        requestLayout();
        invalidate();
    }

    public final boolean k() {
        x17 x17Var;
        em0 em0Var = this.a;
        return (em0Var == null || (x17Var = em0Var.g) == null || !x17Var.b()) ? false : true;
    }

    public final boolean l() {
        x17 x17Var;
        em0 em0Var = this.a;
        return (em0Var == null || (x17Var = em0Var.g) == null || !x17Var.a()) ? false : true;
    }

    public final void m() {
        int M = pm.M(50.0f) + this.I;
        int i = this.K;
        this.M = M + i;
        this.O = Math.max(0, (((getMeasuredWidth() > 0 ? getMeasuredWidth() : pm.q.x) - this.M) - pm.M(16.0f)) - (this.L ? this.c : 0));
        n57 n57Var = this.T;
        String B1 = n57Var != null ? n57Var.B1(false) : h() != null ? h().performer : null;
        n57 n57Var2 = this.T;
        String D1 = n57Var2 != null ? n57Var2.D1(false) : h() != null ? h().title : null;
        boolean isEmpty = TextUtils.isEmpty(D1);
        int i2 = this.J;
        if (isEmpty && TextUtils.isEmpty(B1)) {
            this.P = null;
            this.N = ((i - pm.M(30.0f)) / 2) + i2;
        } else {
            SpannableStringBuilder spannableStringBuilder = (TextUtils.isEmpty(D1) || TextUtils.isEmpty(B1)) ? !TextUtils.isEmpty(D1) ? new SpannableStringBuilder(D1) : new SpannableStringBuilder(B1) : new SpannableStringBuilder(vd4.s(B1, " - ", D1));
            if (!TextUtils.isEmpty(B1)) {
                spannableStringBuilder.setSpan(new wef(pm.o()), 0, B1.length(), 18);
            }
            float M2 = pm.M(16.0f);
            TextPaint textPaint = this.w;
            textPaint.setTextSize(M2);
            this.P = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, textPaint, this.O, TextUtils.TruncateAt.END), textPaint, pm.M(50.0f) + this.O, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.N = pm.M(11.0f) + ((i - pm.M(30.0f)) / 2) + i2;
        }
        this.y.h(this.O, pm.M(30.0f));
    }

    public final void n(boolean z) {
        File M;
        x17 x17Var;
        int i = eve.Te;
        int i2 = eve.Ue;
        int i3 = eve.fd;
        int i4 = eve.gd;
        RadialProgress2 radialProgress2 = this.x;
        radialProgress2.f(i, i2, i3, i4);
        radialProgress2.d = eve.u0(eve.me, this.r);
        this.c0 = true;
        boolean l = l();
        int i5 = this.n;
        if (l) {
            cr3.q(i5).v(this);
            radialProgress2.n(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            p();
            return;
        }
        dsb dsbVar = k() ? this.a.g.h : null;
        String t = sc4.t(null, dsbVar);
        em0 em0Var = this.a;
        boolean z2 = (em0Var == null || (x17Var = em0Var.g) == null || TextUtils.isEmpty(x17Var.e) || !new File(this.a.g.e).exists()) ? false : true;
        if (dsbVar == null) {
            M = null;
        } else {
            sc4.I(i5);
            M = sc4.M(dsbVar, null, true, true);
        }
        boolean z3 = z2 || (M != null && M.exists());
        if (TextUtils.isEmpty(t)) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z3) {
            cr3.q(i5).v(this);
            this.V = (!MediaController.x().H(this.T) || MediaController.x().G()) ? (byte) 0 : (byte) 1;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            cr3.q(i5).a(t, null, this);
            if (sc4.I(i5).V(t)) {
                this.V = (byte) 3;
                Float s = uo5.z().s(t);
                radialProgress2.n(z, s != null ? s.floatValue() : 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), true, z);
            } else {
                this.V = (byte) 2;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            }
        }
        p();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a0 = true;
        this.x.l(this);
        this.y.s = this;
        n(false);
        int i = this.n;
        jq7.f(i).b(this, jq7.j2);
        jq7.f(i).b(this, jq7.h2);
        jq7.f(i).b(this, jq7.i2);
        jq7.f(i).b(this, jq7.g2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a0 = false;
        int i = this.n;
        cr3.q(i).v(this);
        jq7.f(i).n(this, jq7.j2);
        jq7.f(i).n(this, jq7.h2);
        jq7.f(i).n(this, jq7.i2);
        jq7.f(i).n(this, jq7.g2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        fte textSelectionHelper;
        if (getDisplayDocument() != null) {
            this.x.draw(canvas);
            int i = eve.fe;
            ave aveVar = this.r;
            int u0 = eve.u0(i, aveVar);
            int u02 = eve.u0(eve.ge, aveVar);
            int i2 = eve.ie;
            int u03 = eve.u0(i2, aveVar);
            int u04 = eve.u0(i2, aveVar);
            int u05 = eve.u0(eve.he, aveVar);
            hy9 hy9Var = this.y;
            hy9Var.f(u0, u02, u03, u04, u05);
            if (!l()) {
                canvas.save();
                canvas.translate(this.M, this.N);
                hy9Var.b(canvas);
                canvas.restore();
            }
            int u06 = eve.u0(eve.Yd, aveVar);
            TextPaint textPaint = this.w;
            textPaint.setColor(u06);
            if (this.Q != null) {
                canvas.save();
                canvas.translate(pm.M(54.0f) + this.I, pm.M(6.0f) + this.N);
                this.Q.draw(canvas);
                canvas.restore();
            }
            if (this.P != null) {
                textPaint.setColor(eve.u0(eve.A6, aveVar));
                canvas.save();
                canvas.translate(pm.M(54.0f) + this.I, this.N - pm.M(16.0f));
                this.P.draw(canvas);
                canvas.restore();
            }
            ji9 ji9Var = this.S;
            if (ji9Var == null || (textSelectionHelper = ji9Var.a.getTextSelectionHelper()) == null || !textSelectionHelper.w() || !(getParent() instanceof RecyclerView)) {
                return;
            }
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U < 0 || U <= textSelectionHelper.p0 || U > textSelectionHelper.s0) {
                return;
            }
            canvas.drawRoundRect(pm.M(8.0f) + (this.L ? 0 : this.c), pm.M(2.0f), (getWidth() - (this.L ? this.c : 0)) - pm.M(8.0f), pm.M(64.0f), pm.M(8.0f), pm.M(8.0f), this.s);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2 = this.L;
        int i5 = this.c;
        int i6 = 0;
        if (!z2) {
            i6 = i5;
            i5 = 0;
        }
        this.b0.R(i6, i5, i3 - i, pm.M(66.0f));
        m();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        boolean z = this.L;
        int i3 = this.c;
        int i4 = 0;
        if (!z) {
            i4 = i3;
            i3 = 0;
        }
        setMeasuredDimension(size, pm.M(66.0f) + this.b0.T(i4, i3, size));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (!l()) {
            if (this.y.e(x - this.M, y - this.N, actionMasked)) {
                if (actionMasked == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                invalidate();
                return true;
            }
        }
        if (actionMasked == 0) {
            if (x >= this.I) {
                int i = this.K;
                if (x <= r0 + i) {
                    if (y >= this.J && y <= r0 + i) {
                        this.W = true;
                        invalidate();
                        return true;
                    }
                }
            }
        } else if (actionMasked == 1) {
            if (this.W) {
                this.W = false;
                playSoundEffect(0);
                if (l()) {
                    ji9 ji9Var = this.S;
                    if (ji9Var != null) {
                        em0 em0Var = this.a;
                        ni9 ni9Var = ji9Var.a;
                        ArrayList arrayList = ni9Var.w3;
                        oj9 oj9Var = (oj9) ni9Var.k4.remove(em0Var.g);
                        if (oj9Var != null) {
                            oj9Var.b();
                        }
                        int indexOf = arrayList.indexOf(em0Var);
                        if (indexOf >= 0) {
                            gh9 gh9Var = ni9Var.U3;
                            if (gh9Var != null) {
                                gh9Var.d();
                            }
                            arrayList.remove(indexOf);
                            ni9Var.j3.O(true);
                            gh9 gh9Var2 = ni9Var.U3;
                            if (gh9Var2 != null) {
                                gh9Var2.h();
                            }
                        }
                        ni9Var.s3.onContentChanged();
                    }
                } else if (this.T != null) {
                    dsb dsbVar = k() ? this.a.g.h : null;
                    byte b = this.V;
                    RadialProgress2 radialProgress2 = this.x;
                    if (b == 0) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(this.T);
                        if (MediaController.x().m0(arrayList2, this.T, 0L, false, null, 0L)) {
                            this.V = (byte) 1;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    } else if (b != 1) {
                        int i2 = this.n;
                        if (b == 2) {
                            radialProgress2.n(false, 0.0f);
                            sc4.I(i2).a0(dsbVar, this.T, 1, 1);
                            this.V = (byte) 3;
                            radialProgress2.setIcon(getIconForCurrentState(), true, true);
                            invalidate();
                        } else if (b == 3) {
                            sc4.I(i2).g(dsbVar);
                            this.V = (byte) 2;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    } else if (MediaController.x().P(this.T, true)) {
                        this.V = (byte) 0;
                        radialProgress2.setIcon(getIconForCurrentState(), false, true);
                        invalidate();
                    }
                }
                invalidate();
                return true;
            }
        } else if (actionMasked == 3) {
            this.W = false;
        }
        return this.W || super.onTouchEvent(motionEvent);
    }

    public final void p() {
        double d;
        int i;
        n57 n57Var;
        if (!l() && (n57Var = this.T) != null) {
            hy9 hy9Var = this.y;
            if (!hy9Var.e) {
                hy9Var.g(n57Var.b0);
            }
        }
        if (l()) {
            if (h() != null) {
                d = h().duration;
                i = (int) d;
            }
            i = 0;
        } else if (this.T == null || !MediaController.x().H(this.T)) {
            gsb h = h();
            if (h != null) {
                d = h.duration;
                i = (int) d;
            }
            i = 0;
        } else {
            i = this.T.i0;
        }
        String h0 = pm.h0(i, false, false);
        String str = this.R;
        if (str == null || !str.equals(h0)) {
            this.R = h0;
            float M = pm.M(16.0f);
            TextPaint textPaint = this.w;
            textPaint.setTextSize(M);
            this.Q = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        invalidate();
    }

    @Override // xue
    public final void updateColors() {
        RadialProgress2 radialProgress2;
        int i = eve.fg;
        ave aveVar = this.r;
        this.s.setColor(eve.u0(i, aveVar));
        mi4 mi4Var = this.b0;
        if (mi4Var != null) {
            mi4Var.d();
        }
        try {
            if (this.c0 && (radialProgress2 = this.x) != null) {
                radialProgress2.d = eve.u0(eve.me, aveVar);
            }
            if (getBackground() instanceof zg9) {
                ((zg9) getBackground()).a(eve.u0(eve.X5, aveVar));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // ar3
    public final void o(long j, long j2) {
    }
}
