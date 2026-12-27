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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class fv9 extends gv9 implements ypd, god, qv9, m28, zw3 {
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
    public oy9 S;
    public hh7 T;
    public TLRPC.Document U;
    public byte V;
    public boolean W;
    public boolean a0;
    public final pv9 b0;
    public boolean c0;
    public final int n;
    public final bqd r;
    public final Paint s;
    public final TextPaint w;
    public final RadialProgress2 x;
    public final tfa y;

    public fv9(int i, bqd bqdVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new TextPaint(1);
        this.I = an.M(16.0f);
        int M = an.M(10.0f);
        this.J = M;
        int M2 = an.M(44.0f);
        this.K = M2;
        this.n = i;
        this.r = bqdVar;
        setWillNotDraw(false);
        this.H = bx3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, bqdVar);
        this.x = radialProgress2;
        radialProgress2.setCircleRadius(an.M(24.0f));
        int i2 = this.I;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        tfa tfaVar = new tfa(this);
        this.y = tfaVar;
        tfaVar.h = new d79(this, (byte) 6);
        setMinimumHeight(an.M(66.0f));
        pv9 pv9Var = new pv9(context, bqdVar, new jc5(this, (byte) 26));
        this.b0 = pv9Var;
        addView(pv9Var.a, hyg.e(-2, -2, 51));
        updateColors();
    }

    private TLRPC.Document getDisplayDocument() {
        ed7 ed7Var;
        jn0 jn0Var = this.a;
        if (jn0Var == null || (ed7Var = jn0Var.g) == null) {
            return null;
        }
        TLRPC.Document document = ed7Var.h;
        return document != null ? document : ed7Var.i;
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

    @Override // zw3
    public final void F(boolean z) {
        o(true);
    }

    @Override // zw3
    public final void S(String str) {
        this.x.n(true, 1.0f);
        o(true);
    }

    @Override // qv9
    public final boolean a(int i, int i2) {
        return this.b0.f(i, i2);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.fg));
    }

    @Override // qv9
    public final void b() {
        this.b0.i();
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hh7 hh7Var;
        hh7 hh7Var2 = this.T;
        if (hh7Var2 == null || i2 != this.n) {
            return;
        }
        if (i == q28.j2 || i == q28.h2 || i == q28.i2) {
            o(true);
            return;
        }
        if (i == q28.g2) {
            if (hh7Var2.i1() != ((Integer) objArr[0]).intValue() || (hh7Var = MediaController.x().y0) == null) {
                return;
            }
            hh7 hh7Var3 = this.T;
            hh7Var3.b0 = hh7Var.b0;
            hh7Var3.i0 = hh7Var.i0;
            hh7Var3.j0 = hh7Var.j0;
            p();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.b0.c(canvas);
    }

    @Override // gv9
    public final void e(int i) {
        int M = an.M(16.0f);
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

    @Override // god
    public final void g(ArrayList arrayList) {
        this.b0.e(arrayList);
    }

    @Override // qv9
    public jw9 getCaptionEditText() {
        return this.b0.a;
    }

    @Override // zw3
    public int getObserverTag() {
        return this.H;
    }

    @Override // qv9
    public jn0 getRow() {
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

    @Override // zw3
    public final void i(long j, long j2) {
        this.x.n(true, Math.min(1.0f, j2 <= 0 ? 0.0f : j / j2));
        if (this.V != 3) {
            o(true);
        }
    }

    public final void j(jn0 jn0Var, oy9 oy9Var) {
        ed7 ed7Var;
        this.a = jn0Var;
        this.S = oy9Var;
        if (jn0Var != null && jn0Var.g == null) {
            jn0Var.g = new ed7();
        }
        this.L = oo6.a0;
        c(jn0Var);
        this.b0.b();
        TLRPC.Document displayDocument = getDisplayDocument();
        if (displayDocument != this.U) {
            this.U = displayDocument;
            this.T = null;
            this.R = null;
            this.Q = null;
        }
        if (k() && this.T == null && displayDocument != null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = -Long.valueOf(displayDocument.id).hashCode();
            tL_message.peer_id = new TLRPC.TL_peerUser();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser;
            TLRPC.Peer peer = tL_message.peer_id;
            int i = this.n;
            long e = aee.h(i).e();
            peer.user_id = e;
            tL_peerUser.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = displayDocument;
            tL_message.flags |= 768;
            jn0 jn0Var2 = this.a;
            if (jn0Var2 != null && (ed7Var = jn0Var2.g) != null && !TextUtils.isEmpty(ed7Var.e)) {
                tL_message.attachPath = this.a.g.e;
            }
            this.T = new hh7(i, tL_message, false, true);
        }
        m();
        if (this.a0) {
            o(false);
        }
        requestLayout();
        invalidate();
    }

    public final boolean k() {
        ed7 ed7Var;
        jn0 jn0Var = this.a;
        return (jn0Var == null || (ed7Var = jn0Var.g) == null || !ed7Var.b()) ? false : true;
    }

    public final boolean l() {
        ed7 ed7Var;
        jn0 jn0Var = this.a;
        return (jn0Var == null || (ed7Var = jn0Var.g) == null || !ed7Var.a()) ? false : true;
    }

    public final void m() {
        int M = an.M(50.0f) + this.I;
        int i = this.K;
        this.M = M + i;
        this.O = Math.max(0, (((getMeasuredWidth() > 0 ? getMeasuredWidth() : an.q.x) - this.M) - an.M(16.0f)) - (this.L ? this.c : 0));
        hh7 hh7Var = this.T;
        String A1 = hh7Var != null ? hh7Var.A1(false) : h() != null ? h().performer : null;
        hh7 hh7Var2 = this.T;
        String C1 = hh7Var2 != null ? hh7Var2.C1(false) : h() != null ? h().title : null;
        boolean isEmpty = TextUtils.isEmpty(C1);
        int i2 = this.J;
        if (isEmpty && TextUtils.isEmpty(A1)) {
            this.P = null;
            this.N = ((i - an.M(30.0f)) / 2) + i2;
        } else {
            SpannableStringBuilder spannableStringBuilder = (TextUtils.isEmpty(C1) || TextUtils.isEmpty(A1)) ? !TextUtils.isEmpty(C1) ? new SpannableStringBuilder(C1) : new SpannableStringBuilder(A1) : new SpannableStringBuilder(jl4.r(A1, " - ", C1));
            if (!TextUtils.isEmpty(A1)) {
                spannableStringBuilder.setSpan(new wae(an.o()), 0, A1.length(), 18);
            }
            float M2 = an.M(16.0f);
            TextPaint textPaint = this.w;
            textPaint.setTextSize(M2);
            this.P = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, textPaint, this.O, TextUtils.TruncateAt.END), textPaint, an.M(50.0f) + this.O, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.N = an.M(11.0f) + ((i - an.M(30.0f)) / 2) + i2;
        }
        this.y.h(this.O, an.M(30.0f));
    }

    public final void o(boolean z) {
        File M;
        ed7 ed7Var;
        int i = fqd.Te;
        int i2 = fqd.Ue;
        int i3 = fqd.fd;
        int i4 = fqd.gd;
        RadialProgress2 radialProgress2 = this.x;
        radialProgress2.f(i, i2, i3, i4);
        radialProgress2.d = fqd.u0(fqd.me, this.r);
        this.c0 = true;
        boolean l = l();
        int i5 = this.n;
        if (l) {
            bx3.q(i5).v(this);
            radialProgress2.n(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            p();
            return;
        }
        TLRPC.Document document = k() ? this.a.g.h : null;
        String t = gk4.t(null, document);
        jn0 jn0Var = this.a;
        boolean z2 = (jn0Var == null || (ed7Var = jn0Var.g) == null || TextUtils.isEmpty(ed7Var.e) || !new File(this.a.g.e).exists()) ? false : true;
        if (document == null) {
            M = null;
        } else {
            gk4.I(i5);
            M = gk4.M(document, null, true, true);
        }
        boolean z3 = z2 || (M != null && M.exists());
        if (TextUtils.isEmpty(t)) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z3) {
            bx3.q(i5).v(this);
            this.V = (!MediaController.x().H(this.T) || MediaController.x().G()) ? (byte) 0 : (byte) 1;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            bx3.q(i5).a(t, null, this);
            if (gk4.I(i5).V(t)) {
                this.V = (byte) 3;
                Float s = lz5.z().s(t);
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
        q28.f(i).b(this, q28.j2);
        q28.f(i).b(this, q28.h2);
        q28.f(i).b(this, q28.i2);
        q28.f(i).b(this, q28.g2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a0 = false;
        int i = this.n;
        bx3.q(i).v(this);
        q28.f(i).n(this, q28.j2);
        q28.f(i).n(this, q28.h2);
        q28.f(i).n(this, q28.i2);
        q28.f(i).n(this, q28.g2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        hod textSelectionHelper;
        if (getDisplayDocument() != null) {
            this.x.draw(canvas);
            int i = fqd.fe;
            bqd bqdVar = this.r;
            int u0 = fqd.u0(i, bqdVar);
            int u02 = fqd.u0(fqd.ge, bqdVar);
            int i2 = fqd.ie;
            int u03 = fqd.u0(i2, bqdVar);
            int u04 = fqd.u0(i2, bqdVar);
            int u05 = fqd.u0(fqd.he, bqdVar);
            tfa tfaVar = this.y;
            tfaVar.f(u0, u02, u03, u04, u05);
            if (!l()) {
                canvas.save();
                canvas.translate(this.M, this.N);
                tfaVar.b(canvas);
                canvas.restore();
            }
            int u06 = fqd.u0(fqd.Yd, bqdVar);
            TextPaint textPaint = this.w;
            textPaint.setColor(u06);
            if (this.Q != null) {
                canvas.save();
                canvas.translate(an.M(54.0f) + this.I, an.M(6.0f) + this.N);
                this.Q.draw(canvas);
                canvas.restore();
            }
            if (this.P != null) {
                textPaint.setColor(fqd.u0(fqd.A6, bqdVar));
                canvas.save();
                canvas.translate(an.M(54.0f) + this.I, this.N - an.M(16.0f));
                this.P.draw(canvas);
                canvas.restore();
            }
            oy9 oy9Var = this.S;
            if (oy9Var == null || (textSelectionHelper = oy9Var.a.getTextSelectionHelper()) == null || !textSelectionHelper.w() || !(getParent() instanceof RecyclerView)) {
                return;
            }
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U < 0 || U <= textSelectionHelper.p0 || U > textSelectionHelper.s0) {
                return;
            }
            canvas.drawRoundRect(an.M(8.0f) + (this.L ? 0 : this.c), an.M(2.0f), (getWidth() - (this.L ? this.c : 0)) - an.M(8.0f), an.M(64.0f), an.M(8.0f), an.M(8.0f), this.s);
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
        this.b0.g(i6, i5, i3 - i, an.M(66.0f));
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
        setMeasuredDimension(size, an.M(66.0f) + this.b0.h(i4, i3, size));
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
                    oy9 oy9Var = this.S;
                    if (oy9Var != null) {
                        jn0 jn0Var = this.a;
                        uy9 uy9Var = oy9Var.a;
                        ArrayList arrayList = uy9Var.w3;
                        yz9 yz9Var = (yz9) uy9Var.k4.remove(jn0Var.g);
                        if (yz9Var != null) {
                            yz9Var.b();
                        }
                        int indexOf = arrayList.indexOf(jn0Var);
                        if (indexOf >= 0) {
                            jx9 jx9Var = uy9Var.U3;
                            if (jx9Var != null) {
                                jx9Var.d();
                            }
                            arrayList.remove(indexOf);
                            uy9Var.j3.O(true);
                            jx9 jx9Var2 = uy9Var.U3;
                            if (jx9Var2 != null) {
                                jx9Var2.h();
                            }
                        }
                        uy9Var.s3.onContentChanged();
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
                            gk4.I(i2).a0(document, this.T, 1, 1);
                            this.V = (byte) 3;
                            radialProgress2.setIcon(getIconForCurrentState(), true, true);
                            invalidate();
                        } else if (b == 3) {
                            gk4.I(i2).g(document);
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
        hh7 hh7Var;
        if (!l() && (hh7Var = this.T) != null) {
            tfa tfaVar = this.y;
            if (!tfaVar.e) {
                tfaVar.g(hh7Var.b0);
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
        String h0 = an.h0(i, false, false);
        String str = this.R;
        if (str == null || !str.equals(h0)) {
            this.R = h0;
            float M = an.M(16.0f);
            TextPaint textPaint = this.w;
            textPaint.setTextSize(M);
            this.Q = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        invalidate();
    }

    @Override // ypd
    public final void updateColors() {
        RadialProgress2 radialProgress2;
        int i = fqd.fg;
        bqd bqdVar = this.r;
        this.s.setColor(fqd.u0(i, bqdVar));
        pv9 pv9Var = this.b0;
        if (pv9Var != null) {
            pv9Var.a();
        }
        try {
            if (this.c0 && (radialProgress2 = this.x) != null) {
                radialProgress2.d = fqd.u0(fqd.me, bqdVar);
            }
            if (getBackground() instanceof cx9) {
                ((cx9) getBackground()).a(fqd.u0(fqd.X5, bqdVar));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // zw3
    public final void n(long j, long j2) {
    }
}
