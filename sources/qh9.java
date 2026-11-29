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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qh9 extends rh9 implements tqb, bpb, bi9, kp7, qr3 {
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
    public bl9 P;
    public s67 Q;
    public TLRPC.Document R;
    public byte S;
    public boolean T;
    public boolean U;
    public final ai9 V;
    public boolean W;
    public final int n;
    public final wqb r;
    public final Paint s;
    public final TextPaint w;
    public final RadialProgress2 x;
    public final k1a y;

    public qh9(int i, wqb wqbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new TextPaint(1);
        this.F = hm.L(16.0f);
        int L = hm.L(10.0f);
        this.G = L;
        int L2 = hm.L(44.0f);
        this.H = L2;
        this.n = i;
        this.r = wqbVar;
        setWillNotDraw(false);
        this.E = sr3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, wqbVar);
        this.x = radialProgress2;
        radialProgress2.setCircleRadius(hm.L(24.0f));
        int i2 = this.F;
        radialProgress2.p(i2, L, i2 + L2, L2 + L);
        k1a k1aVar = new k1a(this);
        this.y = k1aVar;
        k1aVar.h = new dr8(this, (byte) 7);
        setMinimumHeight(hm.L(66.0f));
        ai9 ai9Var = new ai9(context, wqbVar, new ha9(this, (byte) 2));
        this.V = ai9Var;
        addView(ai9Var.a, dve.e(-2, -2, 51));
        updateColors();
    }

    private TLRPC.Document getDisplayDocument() {
        n27 n27Var;
        ml0 ml0Var = this.a;
        if (ml0Var == null || (n27Var = ml0Var.g) == null) {
            return null;
        }
        TLRPC.Document document = n27Var.h;
        return document != null ? document : n27Var.i;
    }

    private int getIconForCurrentState() {
        if (!m()) {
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

    @Override // qr3
    public final void A(boolean z) {
        o(true);
    }

    @Override // qr3
    public final void N(String str) {
        this.x.o(true, 1.0f);
        o(true);
    }

    @Override // bi9
    public final boolean a(int i, int i2) {
        return this.V.f(i, i2);
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.lg));
    }

    @Override // bi9
    public final void b() {
        this.V.i();
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        s67 s67Var;
        s67 s67Var2 = this.Q;
        if (s67Var2 == null || i2 != this.n) {
            return;
        }
        if (i == op7.h2 || i == op7.f2 || i == op7.g2) {
            o(true);
            return;
        }
        if (i == op7.e2) {
            if (s67Var2.e1() != ((Integer) objArr[0]).intValue() || (s67Var = MediaController.z().v0) == null) {
                return;
            }
            s67 s67Var3 = this.Q;
            s67Var3.b0 = s67Var.b0;
            s67Var3.i0 = s67Var.i0;
            s67Var3.j0 = s67Var.j0;
            p();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.V.c(canvas);
    }

    @Override // rh9
    public final void e(int i) {
        int L = hm.L(16.0f);
        if (this.I) {
            i = 0;
        }
        int i2 = L + i;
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

    @Override // bi9
    public vi9 getCaptionEditText() {
        return this.V.a;
    }

    @Override // qr3
    public int getObserverTag() {
        return this.E;
    }

    @Override // bi9
    public ml0 getRow() {
        return this.a;
    }

    @Override // qr3
    public final void h(long j, long j2) {
        this.x.o(true, Math.min(1.0f, j2 <= 0 ? 0.0f : j / j2));
        if (this.S != 3) {
            o(true);
        }
    }

    public final void i(ml0 ml0Var, bl9 bl9Var) {
        n27 n27Var;
        this.a = ml0Var;
        this.P = bl9Var;
        if (ml0Var != null && ml0Var.g == null) {
            ml0Var.g = new n27();
        }
        this.I = nd6.a0;
        c(ml0Var);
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
            long e = aec.h(i).e();
            peer.user_id = e;
            tL_peerUser.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = displayDocument;
            tL_message.flags |= 768;
            ml0 ml0Var2 = this.a;
            if (ml0Var2 != null && (n27Var = ml0Var2.g) != null && !TextUtils.isEmpty(n27Var.e)) {
                tL_message.attachPath = this.a.g.e;
            }
            this.Q = new s67(i, tL_message, false, true);
        }
        n();
        if (this.U) {
            o(false);
        }
        requestLayout();
        invalidate();
    }

    public final boolean j() {
        n27 n27Var;
        ml0 ml0Var = this.a;
        return (ml0Var == null || (n27Var = ml0Var.g) == null || !n27Var.b()) ? false : true;
    }

    @Override // bpb
    public final void k(ArrayList arrayList) {
        this.V.e(arrayList);
    }

    public final boolean m() {
        n27 n27Var;
        ml0 ml0Var = this.a;
        return (ml0Var == null || (n27Var = ml0Var.g) == null || !n27Var.a()) ? false : true;
    }

    public final void n() {
        int L = hm.L(50.0f) + this.F;
        int i = this.H;
        this.J = L + i;
        this.L = Math.max(0, (((getMeasuredWidth() > 0 ? getMeasuredWidth() : hm.q.x) - this.J) - hm.L(16.0f)) - (this.I ? this.c : 0));
        s67 s67Var = this.Q;
        String w1 = s67Var != null ? s67Var.w1(false) : g() != null ? g().performer : null;
        s67 s67Var2 = this.Q;
        String y1 = s67Var2 != null ? s67Var2.y1(false) : g() != null ? g().title : null;
        boolean isEmpty = TextUtils.isEmpty(y1);
        int i2 = this.G;
        if (isEmpty && TextUtils.isEmpty(w1)) {
            this.M = null;
            this.K = ((i - hm.L(30.0f)) / 2) + i2;
        } else {
            SpannableStringBuilder spannableStringBuilder = (TextUtils.isEmpty(y1) || TextUtils.isEmpty(w1)) ? !TextUtils.isEmpty(y1) ? new SpannableStringBuilder(y1) : new SpannableStringBuilder(w1) : new SpannableStringBuilder(te4.p(w1, " - ", y1));
            if (!TextUtils.isEmpty(w1)) {
                spannableStringBuilder.setSpan(new bbc(hm.o()), 0, w1.length(), 18);
            }
            float L2 = hm.L(16.0f);
            TextPaint textPaint = this.w;
            textPaint.setTextSize(L2);
            this.M = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, textPaint, this.L, TextUtils.TruncateAt.END), textPaint, hm.L(50.0f) + this.L, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.K = hm.L(11.0f) + ((i - hm.L(30.0f)) / 2) + i2;
        }
        this.y.h(this.L, hm.L(30.0f));
    }

    public final void o(boolean z) {
        File J;
        n27 n27Var;
        int i = brb.Ze;
        int i2 = brb.af;
        int i3 = brb.ld;
        int i4 = brb.md;
        RadialProgress2 radialProgress2 = this.x;
        radialProgress2.g(i, i2, i3, i4);
        radialProgress2.d = brb.v0(brb.se, this.r);
        this.W = true;
        boolean m = m();
        int i5 = this.n;
        if (m) {
            sr3.q(i5).v(this);
            radialProgress2.o(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            p();
            return;
        }
        TLRPC.Document document = j() ? this.a.g.h : null;
        String r = ad4.r(null, document);
        ml0 ml0Var = this.a;
        boolean z2 = (ml0Var == null || (n27Var = ml0Var.g) == null || TextUtils.isEmpty(n27Var.e) || !new File(this.a.g.e).exists()) ? false : true;
        if (document == null) {
            J = null;
        } else {
            ad4.G(i5);
            J = ad4.J(document, null, true, true);
        }
        boolean z3 = z2 || (J != null && J.exists());
        if (TextUtils.isEmpty(r)) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z3) {
            sr3.q(i5).v(this);
            this.S = (!MediaController.z().H(this.Q) || MediaController.z().G()) ? (byte) 0 : (byte) 1;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            sr3.q(i5).a(r, null, this);
            if (ad4.G(i5).S(r)) {
                this.S = (byte) 3;
                Float s = dp5.z().s(r);
                radialProgress2.o(z, s != null ? s.floatValue() : 0.0f);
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
        op7.f(i).b(this, op7.h2);
        op7.f(i).b(this, op7.f2);
        op7.f(i).b(this, op7.g2);
        op7.f(i).b(this, op7.e2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U = false;
        int i = this.n;
        sr3.q(i).v(this);
        op7.f(i).n(this, op7.h2);
        op7.f(i).n(this, op7.f2);
        op7.f(i).n(this, op7.g2);
        op7.f(i).n(this, op7.e2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        cpb textSelectionHelper;
        if (getDisplayDocument() != null) {
            this.x.draw(canvas);
            int i = brb.le;
            wqb wqbVar = this.r;
            int v0 = brb.v0(i, wqbVar);
            int v02 = brb.v0(brb.me, wqbVar);
            int i2 = brb.oe;
            int v03 = brb.v0(i2, wqbVar);
            int v04 = brb.v0(i2, wqbVar);
            int v05 = brb.v0(brb.ne, wqbVar);
            k1a k1aVar = this.y;
            k1aVar.f(v0, v02, v03, v04, v05);
            if (!m()) {
                canvas.save();
                canvas.translate(this.J, this.K);
                k1aVar.b(canvas);
                canvas.restore();
            }
            int v06 = brb.v0(brb.ee, wqbVar);
            TextPaint textPaint = this.w;
            textPaint.setColor(v06);
            if (this.N != null) {
                canvas.save();
                canvas.translate(hm.L(54.0f) + this.F, hm.L(6.0f) + this.K);
                this.N.draw(canvas);
                canvas.restore();
            }
            if (this.M != null) {
                textPaint.setColor(brb.v0(brb.G6, wqbVar));
                canvas.save();
                canvas.translate(hm.L(54.0f) + this.F, this.K - hm.L(16.0f));
                this.M.draw(canvas);
                canvas.restore();
            }
            bl9 bl9Var = this.P;
            if (bl9Var == null || (textSelectionHelper = bl9Var.a.getTextSelectionHelper()) == null || !textSelectionHelper.w() || !(getParent() instanceof RecyclerView)) {
                return;
            }
            ((RecyclerView) getParent()).getClass();
            int S = RecyclerView.S(this);
            if (S < 0 || S <= textSelectionHelper.p0 || S > textSelectionHelper.s0) {
                return;
            }
            canvas.drawRoundRect(hm.L(8.0f) + (this.I ? 0 : this.c), hm.L(2.0f), (getWidth() - (this.I ? this.c : 0)) - hm.L(8.0f), hm.L(64.0f), hm.L(8.0f), hm.L(8.0f), this.s);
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
        this.V.g(i6, i5, i3 - i, hm.L(66.0f));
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
        setMeasuredDimension(size, hm.L(66.0f) + this.V.h(i4, i3, size));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (!m()) {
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
                if (m()) {
                    bl9 bl9Var = this.P;
                    if (bl9Var != null) {
                        ml0 ml0Var = this.a;
                        hl9 hl9Var = bl9Var.a;
                        ArrayList arrayList = hl9Var.t3;
                        km9 km9Var = (km9) hl9Var.h4.remove(ml0Var.g);
                        if (km9Var != null) {
                            km9Var.b();
                        }
                        int indexOf = arrayList.indexOf(ml0Var);
                        if (indexOf >= 0) {
                            uj9 uj9Var = hl9Var.R3;
                            if (uj9Var != null) {
                                uj9Var.d();
                            }
                            arrayList.remove(indexOf);
                            hl9Var.g3.O(true);
                            uj9 uj9Var2 = hl9Var.R3;
                            if (uj9Var2 != null) {
                                uj9Var2.h();
                            }
                        }
                        hl9Var.p3.onContentChanged();
                    }
                } else if (this.Q != null) {
                    TLRPC.Document document = j() ? this.a.g.h : null;
                    byte b = this.S;
                    RadialProgress2 radialProgress2 = this.x;
                    if (b == 0) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(this.Q);
                        if (MediaController.z().q0(arrayList2, this.Q, 0L, false, null, 0L)) {
                            this.S = (byte) 1;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    } else if (b != 1) {
                        int i2 = this.n;
                        if (b == 2) {
                            radialProgress2.o(false, 0.0f);
                            ad4.G(i2).X(document, this.Q, 1, 1);
                            this.S = (byte) 3;
                            radialProgress2.setIcon(getIconForCurrentState(), true, true);
                            invalidate();
                        } else if (b == 3) {
                            ad4.G(i2).f(document);
                            this.S = (byte) 2;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    } else if (MediaController.z().U(this.Q, true)) {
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
        s67 s67Var;
        if (!m() && (s67Var = this.Q) != null) {
            k1a k1aVar = this.y;
            if (!k1aVar.e) {
                k1aVar.g(s67Var.b0);
            }
        }
        if (m()) {
            if (g() != null) {
                d = g().duration;
                i = (int) d;
            }
            i = 0;
        } else if (this.Q == null || !MediaController.z().H(this.Q)) {
            TLRPC.TL_documentAttributeAudio g = g();
            if (g != null) {
                d = g.duration;
                i = (int) d;
            }
            i = 0;
        } else {
            i = this.Q.i0;
        }
        String g0 = hm.g0(i, false, false);
        String str = this.O;
        if (str == null || !str.equals(g0)) {
            this.O = g0;
            float L = hm.L(16.0f);
            TextPaint textPaint = this.w;
            textPaint.setTextSize(L);
            this.N = new StaticLayout(g0, textPaint, (int) Math.ceil(textPaint.measureText(g0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        invalidate();
    }

    @Override // tqb
    public final void updateColors() {
        RadialProgress2 radialProgress2;
        int i = brb.lg;
        wqb wqbVar = this.r;
        this.s.setColor(brb.v0(i, wqbVar));
        ai9 ai9Var = this.V;
        if (ai9Var != null) {
            ai9Var.a();
        }
        try {
            if (this.W && (radialProgress2 = this.x) != null) {
                radialProgress2.d = brb.v0(brb.se, wqbVar);
            }
            if (getBackground() instanceof nj9) {
                ((nj9) getBackground()).a(brb.v0(brb.d6, wqbVar));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // qr3
    public final void l(long j, long j2) {
    }
}
