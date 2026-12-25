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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class kv9 extends lv9 implements w6c, e5c, wv9, r28, ex3 {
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
    public uy9 S;
    public qh7 T;
    public TLRPC.Document U;
    public byte V;
    public boolean W;
    public boolean a0;
    public final vv9 b0;
    public boolean c0;
    public final int n;
    public final z6c r;
    public final Paint s;
    public final TextPaint w;
    public final RadialProgress2 x;
    public final aga y;

    public kv9(int i, z6c z6cVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new TextPaint(1);
        this.I = cn.M(16.0f);
        int M = cn.M(10.0f);
        this.J = M;
        int M2 = cn.M(44.0f);
        this.K = M2;
        this.n = i;
        this.r = z6cVar;
        setWillNotDraw(false);
        this.H = gx3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, z6cVar);
        this.x = radialProgress2;
        radialProgress2.setCircleRadius(cn.M(24.0f));
        int i2 = this.I;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        aga agaVar = new aga(this);
        this.y = agaVar;
        agaVar.h = new dv8(this, (byte) 9);
        setMinimumHeight(cn.M(66.0f));
        vv9 vv9Var = new vv9(context, z6cVar, new ef9(this, (byte) 5));
        this.b0 = vv9Var;
        addView(vv9Var.a, eff.e(-2, -2, 51));
        updateColors();
    }

    private TLRPC.Document getDisplayDocument() {
        ld7 ld7Var;
        mn0 mn0Var = this.a;
        if (mn0Var == null || (ld7Var = mn0Var.g) == null) {
            return null;
        }
        TLRPC.Document document = ld7Var.h;
        return document != null ? document : ld7Var.i;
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

    @Override // ex3
    public final void G(boolean z) {
        o(true);
    }

    @Override // ex3
    public final void S(String str) {
        this.x.n(true, 1.0f);
        o(true);
    }

    @Override // wv9
    public final boolean a(int i, int i2) {
        return this.b0.f(i, i2);
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.fg));
    }

    @Override // wv9
    public final void b() {
        this.b0.i();
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qh7 qh7Var;
        qh7 qh7Var2 = this.T;
        if (qh7Var2 == null || i2 != this.n) {
            return;
        }
        if (i == v28.j2 || i == v28.h2 || i == v28.i2) {
            o(true);
            return;
        }
        if (i == v28.g2) {
            if (qh7Var2.i1() != ((Integer) objArr[0]).intValue() || (qh7Var = MediaController.x().y0) == null) {
                return;
            }
            qh7 qh7Var3 = this.T;
            qh7Var3.b0 = qh7Var.b0;
            qh7Var3.i0 = qh7Var.i0;
            qh7Var3.j0 = qh7Var.j0;
            p();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.b0.c(canvas);
    }

    @Override // lv9
    public final void e(int i) {
        int M = cn.M(16.0f);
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

    @Override // e5c
    public final void g(ArrayList arrayList) {
        this.b0.e(arrayList);
    }

    @Override // wv9
    public pw9 getCaptionEditText() {
        return this.b0.a;
    }

    @Override // ex3
    public int getObserverTag() {
        return this.H;
    }

    @Override // wv9
    public mn0 getRow() {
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

    @Override // ex3
    public final void i(long j, long j2) {
        this.x.n(true, Math.min(1.0f, j2 <= 0 ? 0.0f : j / j2));
        if (this.V != 3) {
            o(true);
        }
    }

    public final void j(mn0 mn0Var, uy9 uy9Var) {
        ld7 ld7Var;
        this.a = mn0Var;
        this.S = uy9Var;
        if (mn0Var != null && mn0Var.g == null) {
            mn0Var.g = new ld7();
        }
        this.L = uo6.a0;
        c(mn0Var);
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
            long e = yuc.h(i).e();
            peer.user_id = e;
            tL_peerUser.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = displayDocument;
            tL_message.flags |= 768;
            mn0 mn0Var2 = this.a;
            if (mn0Var2 != null && (ld7Var = mn0Var2.g) != null && !TextUtils.isEmpty(ld7Var.e)) {
                tL_message.attachPath = this.a.g.e;
            }
            this.T = new qh7(i, tL_message, false, true);
        }
        m();
        if (this.a0) {
            o(false);
        }
        requestLayout();
        invalidate();
    }

    public final boolean k() {
        ld7 ld7Var;
        mn0 mn0Var = this.a;
        return (mn0Var == null || (ld7Var = mn0Var.g) == null || !ld7Var.b()) ? false : true;
    }

    public final boolean l() {
        ld7 ld7Var;
        mn0 mn0Var = this.a;
        return (mn0Var == null || (ld7Var = mn0Var.g) == null || !ld7Var.a()) ? false : true;
    }

    public final void m() {
        int M = cn.M(50.0f) + this.I;
        int i = this.K;
        this.M = M + i;
        this.O = Math.max(0, (((getMeasuredWidth() > 0 ? getMeasuredWidth() : cn.q.x) - this.M) - cn.M(16.0f)) - (this.L ? this.c : 0));
        qh7 qh7Var = this.T;
        String A1 = qh7Var != null ? qh7Var.A1(false) : h() != null ? h().performer : null;
        qh7 qh7Var2 = this.T;
        String C1 = qh7Var2 != null ? qh7Var2.C1(false) : h() != null ? h().title : null;
        boolean isEmpty = TextUtils.isEmpty(C1);
        int i2 = this.J;
        if (isEmpty && TextUtils.isEmpty(A1)) {
            this.P = null;
            this.N = ((i - cn.M(30.0f)) / 2) + i2;
        } else {
            SpannableStringBuilder spannableStringBuilder = (TextUtils.isEmpty(C1) || TextUtils.isEmpty(A1)) ? !TextUtils.isEmpty(C1) ? new SpannableStringBuilder(C1) : new SpannableStringBuilder(A1) : new SpannableStringBuilder(pl4.r(A1, " - ", C1));
            if (!TextUtils.isEmpty(A1)) {
                spannableStringBuilder.setSpan(new vrc(cn.o()), 0, A1.length(), 18);
            }
            float M2 = cn.M(16.0f);
            TextPaint textPaint = this.w;
            textPaint.setTextSize(M2);
            this.P = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, textPaint, this.O, TextUtils.TruncateAt.END), textPaint, cn.M(50.0f) + this.O, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.N = cn.M(11.0f) + ((i - cn.M(30.0f)) / 2) + i2;
        }
        this.y.h(this.O, cn.M(30.0f));
    }

    public final void o(boolean z) {
        File M;
        ld7 ld7Var;
        int i = d7c.Te;
        int i2 = d7c.Ue;
        int i3 = d7c.fd;
        int i4 = d7c.gd;
        RadialProgress2 radialProgress2 = this.x;
        radialProgress2.f(i, i2, i3, i4);
        radialProgress2.d = d7c.u0(d7c.me, this.r);
        this.c0 = true;
        boolean l = l();
        int i5 = this.n;
        if (l) {
            gx3.q(i5).v(this);
            radialProgress2.n(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            p();
            return;
        }
        TLRPC.Document document = k() ? this.a.g.h : null;
        String t = mk4.t(null, document);
        mn0 mn0Var = this.a;
        boolean z2 = (mn0Var == null || (ld7Var = mn0Var.g) == null || TextUtils.isEmpty(ld7Var.e) || !new File(this.a.g.e).exists()) ? false : true;
        if (document == null) {
            M = null;
        } else {
            mk4.I(i5);
            M = mk4.M(document, null, true, true);
        }
        boolean z3 = z2 || (M != null && M.exists());
        if (TextUtils.isEmpty(t)) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z3) {
            gx3.q(i5).v(this);
            this.V = (!MediaController.x().H(this.T) || MediaController.x().G()) ? (byte) 0 : (byte) 1;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            gx3.q(i5).a(t, null, this);
            if (mk4.I(i5).V(t)) {
                this.V = (byte) 3;
                Float s = sz5.z().s(t);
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
        v28.f(i).b(this, v28.j2);
        v28.f(i).b(this, v28.h2);
        v28.f(i).b(this, v28.i2);
        v28.f(i).b(this, v28.g2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a0 = false;
        int i = this.n;
        gx3.q(i).v(this);
        v28.f(i).n(this, v28.j2);
        v28.f(i).n(this, v28.h2);
        v28.f(i).n(this, v28.i2);
        v28.f(i).n(this, v28.g2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        f5c textSelectionHelper;
        if (getDisplayDocument() != null) {
            this.x.draw(canvas);
            int i = d7c.fe;
            z6c z6cVar = this.r;
            int u0 = d7c.u0(i, z6cVar);
            int u02 = d7c.u0(d7c.ge, z6cVar);
            int i2 = d7c.ie;
            int u03 = d7c.u0(i2, z6cVar);
            int u04 = d7c.u0(i2, z6cVar);
            int u05 = d7c.u0(d7c.he, z6cVar);
            aga agaVar = this.y;
            agaVar.f(u0, u02, u03, u04, u05);
            if (!l()) {
                canvas.save();
                canvas.translate(this.M, this.N);
                agaVar.b(canvas);
                canvas.restore();
            }
            int u06 = d7c.u0(d7c.Yd, z6cVar);
            TextPaint textPaint = this.w;
            textPaint.setColor(u06);
            if (this.Q != null) {
                canvas.save();
                canvas.translate(cn.M(54.0f) + this.I, cn.M(6.0f) + this.N);
                this.Q.draw(canvas);
                canvas.restore();
            }
            if (this.P != null) {
                textPaint.setColor(d7c.u0(d7c.A6, z6cVar));
                canvas.save();
                canvas.translate(cn.M(54.0f) + this.I, this.N - cn.M(16.0f));
                this.P.draw(canvas);
                canvas.restore();
            }
            uy9 uy9Var = this.S;
            if (uy9Var == null || (textSelectionHelper = uy9Var.a.getTextSelectionHelper()) == null || !textSelectionHelper.w() || !(getParent() instanceof RecyclerView)) {
                return;
            }
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U < 0 || U <= textSelectionHelper.p0 || U > textSelectionHelper.s0) {
                return;
            }
            canvas.drawRoundRect(cn.M(8.0f) + (this.L ? 0 : this.c), cn.M(2.0f), (getWidth() - (this.L ? this.c : 0)) - cn.M(8.0f), cn.M(64.0f), cn.M(8.0f), cn.M(8.0f), this.s);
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
        this.b0.g(i6, i5, i3 - i, cn.M(66.0f));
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
        setMeasuredDimension(size, cn.M(66.0f) + this.b0.h(i4, i3, size));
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
                    uy9 uy9Var = this.S;
                    if (uy9Var != null) {
                        mn0 mn0Var = this.a;
                        az9 az9Var = uy9Var.a;
                        ArrayList arrayList = az9Var.w3;
                        d0a d0aVar = (d0a) az9Var.k4.remove(mn0Var.g);
                        if (d0aVar != null) {
                            d0aVar.b();
                        }
                        int indexOf = arrayList.indexOf(mn0Var);
                        if (indexOf >= 0) {
                            ox9 ox9Var = az9Var.U3;
                            if (ox9Var != null) {
                                ox9Var.d();
                            }
                            arrayList.remove(indexOf);
                            az9Var.j3.O(true);
                            ox9 ox9Var2 = az9Var.U3;
                            if (ox9Var2 != null) {
                                ox9Var2.h();
                            }
                        }
                        az9Var.s3.onContentChanged();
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
                            mk4.I(i2).a0(document, this.T, 1, 1);
                            this.V = (byte) 3;
                            radialProgress2.setIcon(getIconForCurrentState(), true, true);
                            invalidate();
                        } else if (b == 3) {
                            mk4.I(i2).g(document);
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
        qh7 qh7Var;
        if (!l() && (qh7Var = this.T) != null) {
            aga agaVar = this.y;
            if (!agaVar.e) {
                agaVar.g(qh7Var.b0);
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
        String h0 = cn.h0(i, false, false);
        String str = this.R;
        if (str == null || !str.equals(h0)) {
            this.R = h0;
            float M = cn.M(16.0f);
            TextPaint textPaint = this.w;
            textPaint.setTextSize(M);
            this.Q = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        invalidate();
    }

    @Override // w6c
    public final void updateColors() {
        RadialProgress2 radialProgress2;
        int i = d7c.fg;
        z6c z6cVar = this.r;
        this.s.setColor(d7c.u0(i, z6cVar));
        vv9 vv9Var = this.b0;
        if (vv9Var != null) {
            vv9Var.a();
        }
        try {
            if (this.c0 && (radialProgress2 = this.x) != null) {
                radialProgress2.d = d7c.u0(d7c.me, z6cVar);
            }
            if (getBackground() instanceof hx9) {
                ((hx9) getBackground()).a(d7c.u0(d7c.X5, z6cVar));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // ex3
    public final void n(long j, long j2) {
    }
}
