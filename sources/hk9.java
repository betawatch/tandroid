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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class hk9 extends jk9 implements otb, xrb, tk9, zr7, ks3 {
    public final int E;
    public int F;
    public final int G;
    public final int H;
    public boolean I;
    public int J;
    public int K;
    public int L;
    public StaticLayout M;
    public StaticLayout N;
    public String O;
    public rn9 P;
    public s87 Q;
    public TLRPC.Document R;
    public byte S;
    public boolean T;
    public boolean U;
    public final sk9 V;
    public boolean W;
    public final int n;
    public final rtb r;
    public final Paint s;
    public final TextPaint w;
    public final RadialProgress2 x;
    public final b4a y;

    public hk9(int i, rtb rtbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new TextPaint(1);
        this.F = ol.M(16.0f);
        int M = ol.M(10.0f);
        this.G = M;
        int M2 = ol.M(44.0f);
        this.H = M2;
        this.n = i;
        this.r = rtbVar;
        setWillNotDraw(false);
        this.E = ms3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, rtbVar);
        this.x = radialProgress2;
        radialProgress2.setCircleRadius(ol.M(24.0f));
        int i2 = this.F;
        radialProgress2.p(i2, M, i2 + M2, M2 + M);
        b4a b4aVar = new b4a(this);
        this.y = b4aVar;
        b4aVar.h = new xt8(this, (byte) 7);
        setMinimumHeight(ol.M(66.0f));
        sk9 sk9Var = new sk9(context, rtbVar, new fw8(this, (byte) 6));
        this.V = sk9Var;
        addView(sk9Var.a, sye.e(-2, -2, 51));
        updateColors();
    }

    private TLRPC.Document getDisplayDocument() {
        m47 m47Var;
        jl0 jl0Var = this.a;
        if (jl0Var == null || (m47Var = jl0Var.g) == null) {
            return null;
        }
        TLRPC.Document document = m47Var.h;
        return document != null ? document : m47Var.i;
    }

    private int getIconForCurrentState() {
        if (!l()) {
            byte b = this.S;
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

    @Override // ks3
    public final void B(boolean z) {
        o(true);
    }

    @Override // ks3
    public final void O(String str) {
        this.x.o(true, 1.0f);
        o(true);
    }

    @Override // tk9
    public final boolean a(int i, int i2) {
        return this.V.f(i, i2);
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.lg));
    }

    @Override // tk9
    public final void b() {
        this.V.i();
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        s87 s87Var;
        s87 s87Var2 = this.Q;
        if (s87Var2 == null || i2 != this.n) {
            return;
        }
        if (i == ds7.h2 || i == ds7.f2 || i == ds7.g2) {
            o(true);
            return;
        }
        if (i == ds7.e2) {
            if (s87Var2.e1() != ((Integer) objArr[0]).intValue() || (s87Var = MediaController.y().v0) == null) {
                return;
            }
            s87 s87Var3 = this.Q;
            s87Var3.b0 = s87Var.b0;
            s87Var3.i0 = s87Var.i0;
            s87Var3.j0 = s87Var.j0;
            p();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.V.c(canvas);
    }

    @Override // jk9
    public final void e(int i) {
        int M = ol.M(16.0f);
        if (this.I) {
            i = 0;
        }
        int i2 = M + i;
        this.F = i2;
        int i3 = this.H;
        int i4 = this.G;
        this.x.p(i2, i4, i2 + i3, i3 + i4);
        requestLayout();
        invalidate();
    }

    public final TLRPC.TL_documentAttributeAudio g() {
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

    @Override // tk9
    public ml9 getCaptionEditText() {
        return this.V.a;
    }

    @Override // ks3
    public int getObserverTag() {
        return this.E;
    }

    @Override // tk9
    public jl0 getRow() {
        return this.a;
    }

    @Override // ks3
    public final void h(long j, long j2) {
        this.x.o(true, Math.min(1.0f, j2 <= 0 ? 0.0f : j / j2));
        if (this.S != 3) {
            o(true);
        }
    }

    public final void i(jl0 jl0Var, rn9 rn9Var) {
        m47 m47Var;
        this.a = jl0Var;
        this.P = rn9Var;
        if (jl0Var != null && jl0Var.g == null) {
            jl0Var.g = new m47();
        }
        this.I = of6.a0;
        c(jl0Var);
        this.V.b();
        TLRPC.Document displayDocument = getDisplayDocument();
        if (displayDocument != this.R) {
            this.R = displayDocument;
            this.Q = null;
            this.O = null;
            this.N = null;
        }
        if (j() && this.Q == null && displayDocument != null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = -Long.valueOf(displayDocument.id).hashCode();
            tL_message.peer_id = new TLRPC.TL_peerUser();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser;
            TLRPC.Peer peer = tL_message.peer_id;
            int i = this.n;
            long e = xgc.h(i).e();
            peer.user_id = e;
            tL_peerUser.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = displayDocument;
            tL_message.flags |= 768;
            jl0 jl0Var2 = this.a;
            if (jl0Var2 != null && (m47Var = jl0Var2.g) != null && !TextUtils.isEmpty(m47Var.e)) {
                tL_message.attachPath = this.a.g.e;
            }
            this.Q = new s87(i, tL_message, false, true);
        }
        n();
        if (this.U) {
            o(false);
        }
        requestLayout();
        invalidate();
    }

    public final boolean j() {
        m47 m47Var;
        jl0 jl0Var = this.a;
        return (jl0Var == null || (m47Var = jl0Var.g) == null || !m47Var.b()) ? false : true;
    }

    @Override // xrb
    public final void k(ArrayList arrayList) {
        this.V.e(arrayList);
    }

    public final boolean l() {
        m47 m47Var;
        jl0 jl0Var = this.a;
        return (jl0Var == null || (m47Var = jl0Var.g) == null || !m47Var.a()) ? false : true;
    }

    public final void n() {
        int M = ol.M(50.0f) + this.F;
        int i = this.H;
        this.J = M + i;
        this.L = Math.max(0, (((getMeasuredWidth() > 0 ? getMeasuredWidth() : ol.q.x) - this.J) - ol.M(16.0f)) - (this.I ? this.c : 0));
        s87 s87Var = this.Q;
        String w1 = s87Var != null ? s87Var.w1(false) : g() != null ? g().performer : null;
        s87 s87Var2 = this.Q;
        String y1 = s87Var2 != null ? s87Var2.y1(false) : g() != null ? g().title : null;
        boolean isEmpty = TextUtils.isEmpty(y1);
        int i2 = this.G;
        if (isEmpty && TextUtils.isEmpty(w1)) {
            this.M = null;
            this.K = ((i - ol.M(30.0f)) / 2) + i2;
        } else {
            SpannableStringBuilder spannableStringBuilder = (TextUtils.isEmpty(y1) || TextUtils.isEmpty(w1)) ? !TextUtils.isEmpty(y1) ? new SpannableStringBuilder(y1) : new SpannableStringBuilder(w1) : new SpannableStringBuilder(ig4.p(w1, " - ", y1));
            if (!TextUtils.isEmpty(w1)) {
                spannableStringBuilder.setSpan(new ydc(ol.o()), 0, w1.length(), 18);
            }
            float M2 = ol.M(16.0f);
            TextPaint textPaint = this.w;
            textPaint.setTextSize(M2);
            this.M = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, textPaint, this.L, TextUtils.TruncateAt.END), textPaint, ol.M(50.0f) + this.L, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.K = ol.M(11.0f) + ((i - ol.M(30.0f)) / 2) + i2;
        }
        this.y.h(this.L, ol.M(30.0f));
    }

    public final void o(boolean z) {
        File L;
        m47 m47Var;
        int i = wtb.Ze;
        int i2 = wtb.af;
        int i3 = wtb.ld;
        int i4 = wtb.md;
        RadialProgress2 radialProgress2 = this.x;
        radialProgress2.g(i, i2, i3, i4);
        radialProgress2.d = wtb.v0(wtb.se, this.r);
        this.W = true;
        boolean l = l();
        int i5 = this.n;
        if (l) {
            ms3.q(i5).v(this);
            radialProgress2.o(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            p();
            return;
        }
        TLRPC.Document document = j() ? this.a.g.h : null;
        String s = pe4.s(null, document);
        jl0 jl0Var = this.a;
        boolean z2 = (jl0Var == null || (m47Var = jl0Var.g) == null || TextUtils.isEmpty(m47Var.e) || !new File(this.a.g.e).exists()) ? false : true;
        if (document == null) {
            L = null;
        } else {
            pe4.H(i5);
            L = pe4.L(document, null, true, true);
        }
        boolean z3 = z2 || (L != null && L.exists());
        if (TextUtils.isEmpty(s)) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z3) {
            ms3.q(i5).v(this);
            this.S = (!MediaController.y().G(this.Q) || MediaController.y().F()) ? (byte) 0 : (byte) 1;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            ms3.q(i5).a(s, null, this);
            if (pe4.H(i5).U(s)) {
                this.S = (byte) 3;
                Float s2 = br5.z().s(s);
                radialProgress2.o(z, s2 != null ? s2.floatValue() : 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), true, z);
            } else {
                this.S = (byte) 2;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            }
        }
        p();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.U = true;
        this.x.m(this);
        this.y.s = this;
        o(false);
        int i = this.n;
        ds7.f(i).b(this, ds7.h2);
        ds7.f(i).b(this, ds7.f2);
        ds7.f(i).b(this, ds7.g2);
        ds7.f(i).b(this, ds7.e2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U = false;
        int i = this.n;
        ms3.q(i).v(this);
        ds7.f(i).n(this, ds7.h2);
        ds7.f(i).n(this, ds7.f2);
        ds7.f(i).n(this, ds7.g2);
        ds7.f(i).n(this, ds7.e2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        yrb textSelectionHelper;
        if (getDisplayDocument() != null) {
            this.x.draw(canvas);
            int i = wtb.le;
            rtb rtbVar = this.r;
            int v0 = wtb.v0(i, rtbVar);
            int v02 = wtb.v0(wtb.me, rtbVar);
            int i2 = wtb.oe;
            int v03 = wtb.v0(i2, rtbVar);
            int v04 = wtb.v0(i2, rtbVar);
            int v05 = wtb.v0(wtb.ne, rtbVar);
            b4a b4aVar = this.y;
            b4aVar.f(v0, v02, v03, v04, v05);
            if (!l()) {
                canvas.save();
                canvas.translate(this.J, this.K);
                b4aVar.b(canvas);
                canvas.restore();
            }
            int v06 = wtb.v0(wtb.ee, rtbVar);
            TextPaint textPaint = this.w;
            textPaint.setColor(v06);
            if (this.N != null) {
                canvas.save();
                canvas.translate(ol.M(54.0f) + this.F, ol.M(6.0f) + this.K);
                this.N.draw(canvas);
                canvas.restore();
            }
            if (this.M != null) {
                textPaint.setColor(wtb.v0(wtb.G6, rtbVar));
                canvas.save();
                canvas.translate(ol.M(54.0f) + this.F, this.K - ol.M(16.0f));
                this.M.draw(canvas);
                canvas.restore();
            }
            rn9 rn9Var = this.P;
            if (rn9Var == null || (textSelectionHelper = rn9Var.a.getTextSelectionHelper()) == null || !textSelectionHelper.w() || !(getParent() instanceof RecyclerView)) {
                return;
            }
            ((RecyclerView) getParent()).getClass();
            int S = RecyclerView.S(this);
            if (S < 0 || S <= textSelectionHelper.p0 || S > textSelectionHelper.s0) {
                return;
            }
            canvas.drawRoundRect(ol.M(8.0f) + (this.I ? 0 : this.c), ol.M(2.0f), (getWidth() - (this.I ? this.c : 0)) - ol.M(8.0f), ol.M(64.0f), ol.M(8.0f), ol.M(8.0f), this.s);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2 = this.I;
        int i5 = this.c;
        int i6 = 0;
        if (!z2) {
            i6 = i5;
            i5 = 0;
        }
        this.V.g(i6, i5, i3 - i, ol.M(66.0f));
        n();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        boolean z = this.I;
        int i3 = this.c;
        int i4 = 0;
        if (!z) {
            i4 = i3;
            i3 = 0;
        }
        setMeasuredDimension(size, ol.M(66.0f) + this.V.h(i4, i3, size));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (!l()) {
            if (this.y.e(x - this.J, y - this.K, actionMasked)) {
                if (actionMasked == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                invalidate();
                return true;
            }
        }
        if (actionMasked == 0) {
            if (x >= this.F) {
                int i = this.H;
                if (x <= r0 + i) {
                    if (y >= this.G && y <= r0 + i) {
                        this.T = true;
                        invalidate();
                        return true;
                    }
                }
            }
        } else if (actionMasked == 1) {
            if (this.T) {
                this.T = false;
                playSoundEffect(0);
                if (l()) {
                    rn9 rn9Var = this.P;
                    if (rn9Var != null) {
                        jl0 jl0Var = this.a;
                        xn9 xn9Var = rn9Var.a;
                        ArrayList arrayList = xn9Var.t3;
                        bp9 bp9Var = (bp9) xn9Var.h4.remove(jl0Var.g);
                        if (bp9Var != null) {
                            bp9Var.b();
                        }
                        int indexOf = arrayList.indexOf(jl0Var);
                        if (indexOf >= 0) {
                            km9 km9Var = xn9Var.R3;
                            if (km9Var != null) {
                                km9Var.d();
                            }
                            arrayList.remove(indexOf);
                            xn9Var.g3.O(true);
                            km9 km9Var2 = xn9Var.R3;
                            if (km9Var2 != null) {
                                km9Var2.h();
                            }
                        }
                        xn9Var.p3.onContentChanged();
                    }
                } else if (this.Q != null) {
                    TLRPC.Document document = j() ? this.a.g.h : null;
                    byte b = this.S;
                    RadialProgress2 radialProgress2 = this.x;
                    if (b == 0) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(this.Q);
                        if (MediaController.y().p0(arrayList2, this.Q, 0L, false, null, 0L)) {
                            this.S = (byte) 1;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    } else if (b != 1) {
                        int i2 = this.n;
                        if (b == 2) {
                            radialProgress2.o(false, 0.0f);
                            pe4.H(i2).Z(document, this.Q, 1, 1);
                            this.S = (byte) 3;
                            radialProgress2.setIcon(getIconForCurrentState(), true, true);
                            invalidate();
                        } else if (b == 3) {
                            pe4.H(i2).g(document);
                            this.S = (byte) 2;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    } else if (MediaController.y().T(this.Q, true)) {
                        this.S = (byte) 0;
                        radialProgress2.setIcon(getIconForCurrentState(), false, true);
                        invalidate();
                    }
                }
                invalidate();
                return true;
            }
        } else if (actionMasked == 3) {
            this.T = false;
        }
        return this.T || super.onTouchEvent(motionEvent);
    }

    public final void p() {
        double d;
        int i;
        s87 s87Var;
        if (!l() && (s87Var = this.Q) != null) {
            b4a b4aVar = this.y;
            if (!b4aVar.e) {
                b4aVar.g(s87Var.b0);
            }
        }
        if (l()) {
            if (g() != null) {
                d = g().duration;
                i = (int) d;
            }
            i = 0;
        } else if (this.Q == null || !MediaController.y().G(this.Q)) {
            TLRPC.TL_documentAttributeAudio g = g();
            if (g != null) {
                d = g.duration;
                i = (int) d;
            }
            i = 0;
        } else {
            i = this.Q.i0;
        }
        String h0 = ol.h0(i, false, false);
        String str = this.O;
        if (str == null || !str.equals(h0)) {
            this.O = h0;
            float M = ol.M(16.0f);
            TextPaint textPaint = this.w;
            textPaint.setTextSize(M);
            this.N = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        invalidate();
    }

    @Override // otb
    public final void updateColors() {
        RadialProgress2 radialProgress2;
        int i = wtb.lg;
        rtb rtbVar = this.r;
        this.s.setColor(wtb.v0(i, rtbVar));
        sk9 sk9Var = this.V;
        if (sk9Var != null) {
            sk9Var.a();
        }
        try {
            if (this.W && (radialProgress2 = this.x) != null) {
                radialProgress2.d = wtb.v0(wtb.se, rtbVar);
            }
            if (getBackground() instanceof dm9) {
                ((dm9) getBackground()).a(wtb.v0(wtb.d6, rtbVar));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // ks3
    public final void m(long j, long j2) {
    }
}
