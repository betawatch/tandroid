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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class fj9 extends gj9 implements tue, zse, qj9, ss7, js3 {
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
    public im9 S;
    public z77 T;
    public TLRPC.Document U;
    public byte V;
    public boolean W;
    public boolean a0;
    public final gk4 b0;
    public boolean c0;
    public final int n;
    public final wue r;
    public final Paint s;
    public final TextPaint w;
    public final RadialProgress2 x;
    public final r2a y;

    public fj9(int i, wue wueVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new TextPaint(1);
        this.I = pm.M(16.0f);
        int M = pm.M(10.0f);
        this.J = M;
        int M2 = pm.M(44.0f);
        this.K = M2;
        this.n = i;
        this.r = wueVar;
        setWillNotDraw(false);
        this.H = ls3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, wueVar);
        this.x = radialProgress2;
        radialProgress2.setCircleRadius(pm.M(24.0f));
        int i2 = this.I;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        r2a r2aVar = new r2a(this);
        this.y = r2aVar;
        r2aVar.h = new fx6((Object) this, (byte) 20);
        setMinimumHeight(pm.M(66.0f));
        gk4 gk4Var = new gk4(context, wueVar, new m59(this, (byte) 4));
        this.b0 = gk4Var;
        addView((gk9) gk4Var.c, g2i.e(-2, -2, 51));
        updateColors();
    }

    private TLRPC.Document getDisplayDocument() {
        f47 f47Var;
        hm0 hm0Var = this.a;
        if (hm0Var == null || (f47Var = hm0Var.g) == null) {
            return null;
        }
        TLRPC.Document document = f47Var.h;
        return document != null ? document : f47Var.i;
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

    @Override // js3
    public final void G(boolean z) {
        o(true);
    }

    @Override // js3
    public final void S(String str) {
        this.x.n(true, 1.0f);
        o(true);
    }

    @Override // qj9
    public final boolean a(int i, int i2) {
        return this.b0.E(i, i2);
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.fg));
    }

    @Override // qj9
    public final void b() {
        this.b0.L();
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        z77 z77Var;
        z77 z77Var2 = this.T;
        if (z77Var2 == null || i2 != this.n) {
            return;
        }
        if (i == ws7.j2 || i == ws7.h2 || i == ws7.i2) {
            o(true);
            return;
        }
        if (i == ws7.g2) {
            if (z77Var2.j1() != ((Integer) objArr[0]).intValue() || (z77Var = MediaController.x().y0) == null) {
                return;
            }
            z77 z77Var3 = this.T;
            z77Var3.b0 = z77Var.b0;
            z77Var3.i0 = z77Var.i0;
            z77Var3.j0 = z77Var.j0;
            p();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.b0.n(canvas);
    }

    @Override // gj9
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

    @Override // zse
    public final void f(ArrayList arrayList) {
        this.b0.s(arrayList);
    }

    @Override // qj9
    public gk9 getCaptionEditText() {
        return (gk9) this.b0.c;
    }

    @Override // js3
    public int getObserverTag() {
        return this.H;
    }

    @Override // qj9
    public hm0 getRow() {
        return this.a;
    }

    public final TLRPC.TL_documentAttributeAudio h() {
        TLRPC.Document displayDocument = getDisplayDocument();
        if (displayDocument == null) {
            return null;
        }
        for (int i = 0; i < displayDocument.attributes.size(); i++) {
            if (displayDocument.attributes.get(i) instanceof TLRPC.TL_documentAttributeAudio) {
                return (TLRPC.TL_documentAttributeAudio) displayDocument.attributes.get(i);
            }
        }
        return null;
    }

    @Override // js3
    public final void i(long j, long j2) {
        this.x.n(true, Math.min(1.0f, j2 <= 0 ? 0.0f : j / j2));
        if (this.V != 3) {
            o(true);
        }
    }

    public final void j(hm0 hm0Var, im9 im9Var) {
        f47 f47Var;
        this.a = hm0Var;
        this.S = im9Var;
        if (hm0Var != null && hm0Var.g == null) {
            hm0Var.g = new f47();
        }
        this.L = rf6.a0;
        c(hm0Var);
        this.b0.f();
        TLRPC.Document displayDocument = getDisplayDocument();
        if (displayDocument != this.U) {
            this.U = displayDocument;
            this.T = null;
            this.R = null;
            this.Q = null;
        }
        if (k() && this.T == null && displayDocument != null) {
            thc thcVar = new thc();
            thcVar.out = true;
            thcVar.id = -Long.valueOf(displayDocument.id).hashCode();
            thcVar.peer_id = new wnc();
            wnc wncVar = new wnc();
            thcVar.from_id = wncVar;
            bnc bncVar = thcVar.peer_id;
            int i = this.n;
            long e = zhf.h(i).e();
            bncVar.user_id = e;
            wncVar.user_id = e;
            thcVar.date = (int) (System.currentTimeMillis() / 1000);
            thcVar.message = "";
            rfc rfcVar = new rfc();
            thcVar.media = rfcVar;
            rfcVar.flags |= 3;
            rfcVar.document = displayDocument;
            thcVar.flags |= 768;
            hm0 hm0Var2 = this.a;
            if (hm0Var2 != null && (f47Var = hm0Var2.g) != null && !TextUtils.isEmpty(f47Var.e)) {
                thcVar.attachPath = this.a.g.e;
            }
            this.T = new z77(i, thcVar, false, true);
        }
        n();
        if (this.a0) {
            o(false);
        }
        requestLayout();
        invalidate();
    }

    public final boolean k() {
        f47 f47Var;
        hm0 hm0Var = this.a;
        return (hm0Var == null || (f47Var = hm0Var.g) == null || !f47Var.b()) ? false : true;
    }

    public final boolean l() {
        f47 f47Var;
        hm0 hm0Var = this.a;
        return (hm0Var == null || (f47Var = hm0Var.g) == null || !f47Var.a()) ? false : true;
    }

    public final void n() {
        int M = pm.M(50.0f) + this.I;
        int i = this.K;
        this.M = M + i;
        this.O = Math.max(0, (((getMeasuredWidth() > 0 ? getMeasuredWidth() : pm.q.x) - this.M) - pm.M(16.0f)) - (this.L ? this.c : 0));
        z77 z77Var = this.T;
        String B1 = z77Var != null ? z77Var.B1(false) : h() != null ? h().performer : null;
        z77 z77Var2 = this.T;
        String D1 = z77Var2 != null ? z77Var2.D1(false) : h() != null ? h().title : null;
        boolean isEmpty = TextUtils.isEmpty(D1);
        int i2 = this.J;
        if (isEmpty && TextUtils.isEmpty(B1)) {
            this.P = null;
            this.N = ((i - pm.M(30.0f)) / 2) + i2;
        } else {
            SpannableStringBuilder spannableStringBuilder = (TextUtils.isEmpty(D1) || TextUtils.isEmpty(B1)) ? !TextUtils.isEmpty(D1) ? new SpannableStringBuilder(D1) : new SpannableStringBuilder(B1) : new SpannableStringBuilder(of4.s(B1, " - ", D1));
            if (!TextUtils.isEmpty(B1)) {
                spannableStringBuilder.setSpan(new xef(pm.o()), 0, B1.length(), 18);
            }
            float M2 = pm.M(16.0f);
            TextPaint textPaint = this.w;
            textPaint.setTextSize(M2);
            this.P = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, textPaint, this.O, TextUtils.TruncateAt.END), textPaint, pm.M(50.0f) + this.O, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.N = pm.M(11.0f) + ((i - pm.M(30.0f)) / 2) + i2;
        }
        this.y.h(this.O, pm.M(30.0f));
    }

    public final void o(boolean z) {
        File M;
        f47 f47Var;
        int i = ave.Te;
        int i2 = ave.Ue;
        int i3 = ave.fd;
        int i4 = ave.gd;
        RadialProgress2 radialProgress2 = this.x;
        radialProgress2.f(i, i2, i3, i4);
        radialProgress2.d = ave.u0(ave.me, this.r);
        this.c0 = true;
        boolean l = l();
        int i5 = this.n;
        if (l) {
            ls3.q(i5).v(this);
            radialProgress2.n(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            p();
            return;
        }
        TLRPC.Document document = k() ? this.a.g.h : null;
        String t = le4.t(null, document);
        hm0 hm0Var = this.a;
        boolean z2 = (hm0Var == null || (f47Var = hm0Var.g) == null || TextUtils.isEmpty(f47Var.e) || !new File(this.a.g.e).exists()) ? false : true;
        if (document == null) {
            M = null;
        } else {
            le4.I(i5);
            M = le4.M(document, null, true, true);
        }
        boolean z3 = z2 || (M != null && M.exists());
        if (TextUtils.isEmpty(t)) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z3) {
            ls3.q(i5).v(this);
            this.V = (!MediaController.x().H(this.T) || MediaController.x().G()) ? (byte) 0 : (byte) 1;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            ls3.q(i5).a(t, null, this);
            if (le4.I(i5).V(t)) {
                this.V = (byte) 3;
                Float s = sq5.z().s(t);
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
        o(false);
        int i = this.n;
        ws7.f(i).b(this, ws7.j2);
        ws7.f(i).b(this, ws7.h2);
        ws7.f(i).b(this, ws7.i2);
        ws7.f(i).b(this, ws7.g2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a0 = false;
        int i = this.n;
        ls3.q(i).v(this);
        ws7.f(i).n(this, ws7.j2);
        ws7.f(i).n(this, ws7.h2);
        ws7.f(i).n(this, ws7.i2);
        ws7.f(i).n(this, ws7.g2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ate textSelectionHelper;
        if (getDisplayDocument() != null) {
            this.x.draw(canvas);
            int i = ave.fe;
            wue wueVar = this.r;
            int u0 = ave.u0(i, wueVar);
            int u02 = ave.u0(ave.ge, wueVar);
            int i2 = ave.ie;
            int u03 = ave.u0(i2, wueVar);
            int u04 = ave.u0(i2, wueVar);
            int u05 = ave.u0(ave.he, wueVar);
            r2a r2aVar = this.y;
            r2aVar.f(u0, u02, u03, u04, u05);
            if (!l()) {
                canvas.save();
                canvas.translate(this.M, this.N);
                r2aVar.b(canvas);
                canvas.restore();
            }
            int u06 = ave.u0(ave.Yd, wueVar);
            TextPaint textPaint = this.w;
            textPaint.setColor(u06);
            if (this.Q != null) {
                canvas.save();
                canvas.translate(pm.M(54.0f) + this.I, pm.M(6.0f) + this.N);
                this.Q.draw(canvas);
                canvas.restore();
            }
            if (this.P != null) {
                textPaint.setColor(ave.u0(ave.A6, wueVar));
                canvas.save();
                canvas.translate(pm.M(54.0f) + this.I, this.N - pm.M(16.0f));
                this.P.draw(canvas);
                canvas.restore();
            }
            im9 im9Var = this.S;
            if (im9Var == null || (textSelectionHelper = im9Var.a.getTextSelectionHelper()) == null || !textSelectionHelper.w() || !(getParent() instanceof RecyclerView)) {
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
        this.b0.F(i6, i5, i3 - i, pm.M(66.0f));
        n();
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
        setMeasuredDimension(size, pm.M(66.0f) + this.b0.G(i4, i3, size));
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
                    im9 im9Var = this.S;
                    if (im9Var != null) {
                        hm0 hm0Var = this.a;
                        om9 om9Var = im9Var.a;
                        ArrayList arrayList = om9Var.w3;
                        rn9 rn9Var = (rn9) om9Var.k4.remove(hm0Var.g);
                        if (rn9Var != null) {
                            rn9Var.b();
                        }
                        int indexOf = arrayList.indexOf(hm0Var);
                        if (indexOf >= 0) {
                            dl9 dl9Var = om9Var.U3;
                            if (dl9Var != null) {
                                dl9Var.d();
                            }
                            arrayList.remove(indexOf);
                            om9Var.j3.O(true);
                            dl9 dl9Var2 = om9Var.U3;
                            if (dl9Var2 != null) {
                                dl9Var2.h();
                            }
                        }
                        om9Var.s3.onContentChanged();
                    }
                } else if (this.T != null) {
                    TLRPC.Document document = k() ? this.a.g.h : null;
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
                            le4.I(i2).a0(document, this.T, 1, 1);
                            this.V = (byte) 3;
                            radialProgress2.setIcon(getIconForCurrentState(), true, true);
                            invalidate();
                        } else if (b == 3) {
                            le4.I(i2).g(document);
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
        z77 z77Var;
        if (!l() && (z77Var = this.T) != null) {
            r2a r2aVar = this.y;
            if (!r2aVar.e) {
                r2aVar.g(z77Var.b0);
            }
        }
        if (l()) {
            if (h() != null) {
                d = h().duration;
                i = (int) d;
            }
            i = 0;
        } else if (this.T == null || !MediaController.x().H(this.T)) {
            TLRPC.TL_documentAttributeAudio h = h();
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

    @Override // tue
    public final void updateColors() {
        RadialProgress2 radialProgress2;
        int i = ave.fg;
        wue wueVar = this.r;
        this.s.setColor(ave.u0(i, wueVar));
        gk4 gk4Var = this.b0;
        if (gk4Var != null) {
            gk4Var.d();
        }
        try {
            if (this.c0 && (radialProgress2 = this.x) != null) {
                radialProgress2.d = ave.u0(ave.me, wueVar);
            }
            if (getBackground() instanceof wk9) {
                ((wk9) getBackground()).a(ave.u0(ave.X5, wueVar));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // js3
    public final void m(long j, long j2) {
    }
}
