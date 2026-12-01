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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class sj9 extends tj9 implements vsb, drb, dk9, jr7, rr3 {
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
    public bn9 P;
    public a87 Q;
    public TLRPC.Document R;
    public byte S;
    public boolean T;
    public boolean U;
    public final ck9 V;
    public boolean W;
    public final int n;
    public final ysb r;
    public final Paint s;
    public final TextPaint w;
    public final RadialProgress2 x;
    public final l3a y;

    public sj9(int i, ysb ysbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new TextPaint(1);
        this.F = gl.M(16.0f);
        int M = gl.M(10.0f);
        this.G = M;
        int M2 = gl.M(44.0f);
        this.H = M2;
        this.n = i;
        this.r = ysbVar;
        setWillNotDraw(false);
        this.E = tr3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, ysbVar);
        this.x = radialProgress2;
        radialProgress2.setCircleRadius(gl.M(24.0f));
        int i2 = this.F;
        radialProgress2.p(i2, M, i2 + M2, M2 + M);
        l3a l3aVar = new l3a(this);
        this.y = l3aVar;
        l3aVar.h = new ic9(this, (byte) 2);
        setMinimumHeight(gl.M(66.0f));
        ck9 ck9Var = new ck9(context, ysbVar, new ac9(this, (byte) 3));
        this.V = ck9Var;
        addView(ck9Var.a, uxe.e(-2, -2, 51));
        updateColors();
    }

    private TLRPC.Document getDisplayDocument() {
        u37 u37Var;
        xk0 xk0Var = this.a;
        if (xk0Var == null || (u37Var = xk0Var.g) == null) {
            return null;
        }
        TLRPC.Document document = u37Var.h;
        return document != null ? document : u37Var.i;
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

    @Override // rr3
    public final void B(boolean z) {
        o(true);
    }

    @Override // rr3
    public final void N(String str) {
        this.x.o(true, 1.0f);
        o(true);
    }

    @Override // dk9
    public final boolean a(int i, int i2) {
        return this.V.f(i, i2);
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.lg));
    }

    @Override // dk9
    public final void b() {
        this.V.i();
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        a87 a87Var;
        a87 a87Var2 = this.Q;
        if (a87Var2 == null || i2 != this.n) {
            return;
        }
        if (i == nr7.h2 || i == nr7.f2 || i == nr7.g2) {
            o(true);
            return;
        }
        if (i == nr7.e2) {
            if (a87Var2.e1() != ((Integer) objArr[0]).intValue() || (a87Var = MediaController.z().v0) == null) {
                return;
            }
            a87 a87Var3 = this.Q;
            a87Var3.b0 = a87Var.b0;
            a87Var3.i0 = a87Var.i0;
            a87Var3.j0 = a87Var.j0;
            p();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.V.c(canvas);
    }

    @Override // tj9
    public final void e(int i) {
        int M = gl.M(16.0f);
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

    @Override // dk9
    public wk9 getCaptionEditText() {
        return this.V.a;
    }

    @Override // rr3
    public int getObserverTag() {
        return this.E;
    }

    @Override // dk9
    public xk0 getRow() {
        return this.a;
    }

    @Override // rr3
    public final void h(long j, long j2) {
        this.x.o(true, Math.min(1.0f, j2 <= 0 ? 0.0f : j / j2));
        if (this.S != 3) {
            o(true);
        }
    }

    public final void i(xk0 xk0Var, bn9 bn9Var) {
        u37 u37Var;
        this.a = xk0Var;
        this.P = bn9Var;
        if (xk0Var != null && xk0Var.g == null) {
            xk0Var.g = new u37();
        }
        this.I = ve6.a0;
        c(xk0Var);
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
            long e = bgc.h(i).e();
            peer.user_id = e;
            tL_peerUser.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = displayDocument;
            tL_message.flags |= 768;
            xk0 xk0Var2 = this.a;
            if (xk0Var2 != null && (u37Var = xk0Var2.g) != null && !TextUtils.isEmpty(u37Var.e)) {
                tL_message.attachPath = this.a.g.e;
            }
            this.Q = new a87(i, tL_message, false, true);
        }
        n();
        if (this.U) {
            o(false);
        }
        requestLayout();
        invalidate();
    }

    public final boolean j() {
        u37 u37Var;
        xk0 xk0Var = this.a;
        return (xk0Var == null || (u37Var = xk0Var.g) == null || !u37Var.b()) ? false : true;
    }

    @Override // drb
    public final void k(ArrayList arrayList) {
        this.V.e(arrayList);
    }

    public final boolean m() {
        u37 u37Var;
        xk0 xk0Var = this.a;
        return (xk0Var == null || (u37Var = xk0Var.g) == null || !u37Var.a()) ? false : true;
    }

    public final void n() {
        int M = gl.M(50.0f) + this.F;
        int i = this.H;
        this.J = M + i;
        this.L = Math.max(0, (((getMeasuredWidth() > 0 ? getMeasuredWidth() : gl.q.x) - this.J) - gl.M(16.0f)) - (this.I ? this.c : 0));
        a87 a87Var = this.Q;
        String w1 = a87Var != null ? a87Var.w1(false) : g() != null ? g().performer : null;
        a87 a87Var2 = this.Q;
        String y1 = a87Var2 != null ? a87Var2.y1(false) : g() != null ? g().title : null;
        boolean isEmpty = TextUtils.isEmpty(y1);
        int i2 = this.G;
        if (isEmpty && TextUtils.isEmpty(w1)) {
            this.M = null;
            this.K = ((i - gl.M(30.0f)) / 2) + i2;
        } else {
            SpannableStringBuilder spannableStringBuilder = (TextUtils.isEmpty(y1) || TextUtils.isEmpty(w1)) ? !TextUtils.isEmpty(y1) ? new SpannableStringBuilder(y1) : new SpannableStringBuilder(w1) : new SpannableStringBuilder(of4.q(w1, " - ", y1));
            if (!TextUtils.isEmpty(w1)) {
                spannableStringBuilder.setSpan(new cdc(gl.o()), 0, w1.length(), 18);
            }
            float M2 = gl.M(16.0f);
            TextPaint textPaint = this.w;
            textPaint.setTextSize(M2);
            this.M = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, textPaint, this.L, TextUtils.TruncateAt.END), textPaint, gl.M(50.0f) + this.L, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.K = gl.M(11.0f) + ((i - gl.M(30.0f)) / 2) + i2;
        }
        this.y.h(this.L, gl.M(30.0f));
    }

    public final void o(boolean z) {
        File L;
        u37 u37Var;
        int i = ctb.Ze;
        int i2 = ctb.af;
        int i3 = ctb.ld;
        int i4 = ctb.md;
        RadialProgress2 radialProgress2 = this.x;
        radialProgress2.g(i, i2, i3, i4);
        radialProgress2.d = ctb.v0(ctb.se, this.r);
        this.W = true;
        boolean m = m();
        int i5 = this.n;
        if (m) {
            tr3.q(i5).v(this);
            radialProgress2.o(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            p();
            return;
        }
        TLRPC.Document document = j() ? this.a.g.h : null;
        String s = vd4.s(null, document);
        xk0 xk0Var = this.a;
        boolean z2 = (xk0Var == null || (u37Var = xk0Var.g) == null || TextUtils.isEmpty(u37Var.e) || !new File(this.a.g.e).exists()) ? false : true;
        if (document == null) {
            L = null;
        } else {
            vd4.H(i5);
            L = vd4.L(document, null, true, true);
        }
        boolean z3 = z2 || (L != null && L.exists());
        if (TextUtils.isEmpty(s)) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z3) {
            tr3.q(i5).v(this);
            this.S = (!MediaController.z().H(this.Q) || MediaController.z().G()) ? (byte) 0 : (byte) 1;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            tr3.q(i5).a(s, null, this);
            if (vd4.H(i5).U(s)) {
                this.S = (byte) 3;
                Float s2 = iq5.z().s(s);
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
        nr7.f(i).b(this, nr7.h2);
        nr7.f(i).b(this, nr7.f2);
        nr7.f(i).b(this, nr7.g2);
        nr7.f(i).b(this, nr7.e2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U = false;
        int i = this.n;
        tr3.q(i).v(this);
        nr7.f(i).n(this, nr7.h2);
        nr7.f(i).n(this, nr7.f2);
        nr7.f(i).n(this, nr7.g2);
        nr7.f(i).n(this, nr7.e2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        erb textSelectionHelper;
        if (getDisplayDocument() != null) {
            this.x.draw(canvas);
            int i = ctb.le;
            ysb ysbVar = this.r;
            int v0 = ctb.v0(i, ysbVar);
            int v02 = ctb.v0(ctb.me, ysbVar);
            int i2 = ctb.oe;
            int v03 = ctb.v0(i2, ysbVar);
            int v04 = ctb.v0(i2, ysbVar);
            int v05 = ctb.v0(ctb.ne, ysbVar);
            l3a l3aVar = this.y;
            l3aVar.f(v0, v02, v03, v04, v05);
            if (!m()) {
                canvas.save();
                canvas.translate(this.J, this.K);
                l3aVar.b(canvas);
                canvas.restore();
            }
            int v06 = ctb.v0(ctb.ee, ysbVar);
            TextPaint textPaint = this.w;
            textPaint.setColor(v06);
            if (this.N != null) {
                canvas.save();
                canvas.translate(gl.M(54.0f) + this.F, gl.M(6.0f) + this.K);
                this.N.draw(canvas);
                canvas.restore();
            }
            if (this.M != null) {
                textPaint.setColor(ctb.v0(ctb.G6, ysbVar));
                canvas.save();
                canvas.translate(gl.M(54.0f) + this.F, this.K - gl.M(16.0f));
                this.M.draw(canvas);
                canvas.restore();
            }
            bn9 bn9Var = this.P;
            if (bn9Var == null || (textSelectionHelper = bn9Var.a.getTextSelectionHelper()) == null || !textSelectionHelper.w() || !(getParent() instanceof RecyclerView)) {
                return;
            }
            ((RecyclerView) getParent()).getClass();
            int S = RecyclerView.S(this);
            if (S < 0 || S <= textSelectionHelper.p0 || S > textSelectionHelper.s0) {
                return;
            }
            canvas.drawRoundRect(gl.M(8.0f) + (this.I ? 0 : this.c), gl.M(2.0f), (getWidth() - (this.I ? this.c : 0)) - gl.M(8.0f), gl.M(64.0f), gl.M(8.0f), gl.M(8.0f), this.s);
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
        this.V.g(i6, i5, i3 - i, gl.M(66.0f));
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
        setMeasuredDimension(size, gl.M(66.0f) + this.V.h(i4, i3, size));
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
                    bn9 bn9Var = this.P;
                    if (bn9Var != null) {
                        xk0 xk0Var = this.a;
                        hn9 hn9Var = bn9Var.a;
                        ArrayList arrayList = hn9Var.t3;
                        ko9 ko9Var = (ko9) hn9Var.h4.remove(xk0Var.g);
                        if (ko9Var != null) {
                            ko9Var.b();
                        }
                        int indexOf = arrayList.indexOf(xk0Var);
                        if (indexOf >= 0) {
                            ul9 ul9Var = hn9Var.R3;
                            if (ul9Var != null) {
                                ul9Var.d();
                            }
                            arrayList.remove(indexOf);
                            hn9Var.g3.O(true);
                            ul9 ul9Var2 = hn9Var.R3;
                            if (ul9Var2 != null) {
                                ul9Var2.h();
                            }
                        }
                        hn9Var.p3.onContentChanged();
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
                            vd4.H(i2).Z(document, this.Q, 1, 1);
                            this.S = (byte) 3;
                            radialProgress2.setIcon(getIconForCurrentState(), true, true);
                            invalidate();
                        } else if (b == 3) {
                            vd4.H(i2).g(document);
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
        a87 a87Var;
        if (!m() && (a87Var = this.Q) != null) {
            l3a l3aVar = this.y;
            if (!l3aVar.e) {
                l3aVar.g(a87Var.b0);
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
        String h0 = gl.h0(i, false, false);
        String str = this.O;
        if (str == null || !str.equals(h0)) {
            this.O = h0;
            float M = gl.M(16.0f);
            TextPaint textPaint = this.w;
            textPaint.setTextSize(M);
            this.N = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        invalidate();
    }

    @Override // vsb
    public final void updateColors() {
        RadialProgress2 radialProgress2;
        int i = ctb.lg;
        ysb ysbVar = this.r;
        this.s.setColor(ctb.v0(i, ysbVar));
        ck9 ck9Var = this.V;
        if (ck9Var != null) {
            ck9Var.a();
        }
        try {
            if (this.W && (radialProgress2 = this.x) != null) {
                radialProgress2.d = ctb.v0(ctb.se, ysbVar);
            }
            if (getBackground() instanceof nl9) {
                ((nl9) getBackground()).a(ctb.v0(ctb.d6, ysbVar));
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // rr3
    public final void l(long j, long j2) {
    }
}
