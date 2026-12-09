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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class um9 extends vm9 implements fwb, oub, fn9, zu7, us3 {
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
    public dq9 P;
    public pa7 Q;
    public TLRPC.Document R;
    public byte S;
    public boolean T;
    public boolean U;
    public final en9 V;
    public boolean W;
    public final int n;
    public final iwb r;
    public final Paint s;
    public final TextPaint w;
    public final RadialProgress2 x;
    public final o6a y;

    public um9(int i, iwb iwbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new TextPaint(1);
        this.F = bm.M(16.0f);
        int M = bm.M(10.0f);
        this.G = M;
        int M2 = bm.M(44.0f);
        this.H = M2;
        this.n = i;
        this.r = iwbVar;
        setWillNotDraw(false);
        this.E = ws3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, iwbVar);
        this.x = radialProgress2;
        radialProgress2.setCircleRadius(bm.M(24.0f));
        int i2 = this.F;
        radialProgress2.p(i2, M, i2 + M2, M2 + M);
        o6a o6aVar = new o6a(this);
        this.y = o6aVar;
        o6aVar.h = new sm9(this, (byte) 0);
        setMinimumHeight(bm.M(66.0f));
        en9 en9Var = new en9(context, iwbVar, new wl8(this, (byte) 9));
        this.V = en9Var;
        addView(en9Var.a, k1f.e(-2, -2, 51));
        updateColors();
    }

    private TLRPC.Document getDisplayDocument() {
        i67 i67Var;
        vl0 vl0Var = this.a;
        if (vl0Var == null || (i67Var = vl0Var.g) == null) {
            return null;
        }
        TLRPC.Document document = i67Var.h;
        return document != null ? document : i67Var.i;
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

    @Override // us3
    public final void C(boolean z) {
        o(true);
    }

    @Override // us3
    public final void O(String str) {
        this.x.o(true, 1.0f);
        o(true);
    }

    @Override // fn9
    public final boolean a(int i, int i2) {
        return this.V.f(i, i2);
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.lg));
    }

    @Override // fn9
    public final void b() {
        this.V.i();
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pa7 pa7Var;
        pa7 pa7Var2 = this.Q;
        if (pa7Var2 == null || i2 != this.n) {
            return;
        }
        if (i == dv7.j2 || i == dv7.h2 || i == dv7.i2) {
            o(true);
            return;
        }
        if (i == dv7.g2) {
            if (pa7Var2.f1() != ((Integer) objArr[0]).intValue() || (pa7Var = MediaController.z().v0) == null) {
                return;
            }
            pa7 pa7Var3 = this.Q;
            pa7Var3.b0 = pa7Var.b0;
            pa7Var3.i0 = pa7Var.i0;
            pa7Var3.j0 = pa7Var.j0;
            p();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.V.c(canvas);
    }

    @Override // vm9
    public final void e(int i) {
        int M = bm.M(16.0f);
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

    @Override // fn9
    public yn9 getCaptionEditText() {
        return this.V.a;
    }

    @Override // us3
    public int getObserverTag() {
        return this.E;
    }

    @Override // fn9
    public vl0 getRow() {
        return this.a;
    }

    @Override // us3
    public final void h(long j, long j2) {
        this.x.o(true, Math.min(1.0f, j2 <= 0 ? 0.0f : j / j2));
        if (this.S != 3) {
            o(true);
        }
    }

    public final void i(vl0 vl0Var, dq9 dq9Var) {
        i67 i67Var;
        this.a = vl0Var;
        this.P = dq9Var;
        if (vl0Var != null && vl0Var.g == null) {
            vl0Var.g = new i67();
        }
        this.I = kh6.a0;
        c(vl0Var);
        this.V.b();
        TLRPC.Document displayDocument = getDisplayDocument();
        if (displayDocument != this.R) {
            this.R = displayDocument;
            this.Q = null;
            this.O = null;
            this.N = null;
        }
        if (k() && this.Q == null && displayDocument != null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = -Long.valueOf(displayDocument.id).hashCode();
            tL_message.peer_id = new TLRPC.TL_peerUser();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser;
            TLRPC.Peer peer = tL_message.peer_id;
            int i = this.n;
            long e = njc.h(i).e();
            peer.user_id = e;
            tL_peerUser.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = displayDocument;
            tL_message.flags |= 768;
            vl0 vl0Var2 = this.a;
            if (vl0Var2 != null && (i67Var = vl0Var2.g) != null && !TextUtils.isEmpty(i67Var.e)) {
                tL_message.attachPath = this.a.g.e;
            }
            this.Q = new pa7(i, tL_message, false, true);
        }
        n();
        if (this.U) {
            o(false);
        }
        requestLayout();
        invalidate();
    }

    @Override // oub
    public final void j(ArrayList arrayList) {
        this.V.e(arrayList);
    }

    public final boolean k() {
        i67 i67Var;
        vl0 vl0Var = this.a;
        return (vl0Var == null || (i67Var = vl0Var.g) == null || !i67Var.b()) ? false : true;
    }

    public final boolean l() {
        i67 i67Var;
        vl0 vl0Var = this.a;
        return (vl0Var == null || (i67Var = vl0Var.g) == null || !i67Var.a()) ? false : true;
    }

    public final void n() {
        int M = bm.M(50.0f) + this.F;
        int i = this.H;
        this.J = M + i;
        this.L = Math.max(0, (((getMeasuredWidth() > 0 ? getMeasuredWidth() : bm.q.x) - this.J) - bm.M(16.0f)) - (this.I ? this.c : 0));
        pa7 pa7Var = this.Q;
        String x1 = pa7Var != null ? pa7Var.x1(false) : g() != null ? g().performer : null;
        pa7 pa7Var2 = this.Q;
        String z1 = pa7Var2 != null ? pa7Var2.z1(false) : g() != null ? g().title : null;
        boolean isEmpty = TextUtils.isEmpty(z1);
        int i2 = this.G;
        if (isEmpty && TextUtils.isEmpty(x1)) {
            this.M = null;
            this.K = ((i - bm.M(30.0f)) / 2) + i2;
        } else {
            SpannableStringBuilder spannableStringBuilder = (TextUtils.isEmpty(z1) || TextUtils.isEmpty(x1)) ? !TextUtils.isEmpty(z1) ? new SpannableStringBuilder(z1) : new SpannableStringBuilder(x1) : new SpannableStringBuilder(bh4.p(x1, " - ", z1));
            if (!TextUtils.isEmpty(x1)) {
                spannableStringBuilder.setSpan(new pgc(bm.o()), 0, x1.length(), 18);
            }
            float M2 = bm.M(16.0f);
            TextPaint textPaint = this.w;
            textPaint.setTextSize(M2);
            this.M = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, textPaint, this.L, TextUtils.TruncateAt.END), textPaint, bm.M(50.0f) + this.L, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.K = bm.M(11.0f) + ((i - bm.M(30.0f)) / 2) + i2;
        }
        this.y.h(this.L, bm.M(30.0f));
    }

    public final void o(boolean z) {
        File L;
        i67 i67Var;
        int i = nwb.Ze;
        int i2 = nwb.af;
        int i3 = nwb.ld;
        int i4 = nwb.md;
        RadialProgress2 radialProgress2 = this.x;
        radialProgress2.g(i, i2, i3, i4);
        radialProgress2.d = nwb.w0(nwb.se, this.r);
        this.W = true;
        boolean l = l();
        int i5 = this.n;
        if (l) {
            ws3.q(i5).v(this);
            radialProgress2.o(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            p();
            return;
        }
        TLRPC.Document document = k() ? this.a.g.h : null;
        String s = hf4.s(null, document);
        vl0 vl0Var = this.a;
        boolean z2 = (vl0Var == null || (i67Var = vl0Var.g) == null || TextUtils.isEmpty(i67Var.e) || !new File(this.a.g.e).exists()) ? false : true;
        if (document == null) {
            L = null;
        } else {
            hf4.H(i5);
            L = hf4.L(document, null, true, true);
        }
        boolean z3 = z2 || (L != null && L.exists());
        if (TextUtils.isEmpty(s)) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z3) {
            ws3.q(i5).v(this);
            this.S = (!MediaController.z().H(this.Q) || MediaController.z().G()) ? (byte) 0 : (byte) 1;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            ws3.q(i5).a(s, null, this);
            if (hf4.H(i5).U(s)) {
                this.S = (byte) 3;
                Float s2 = vs5.z().s(s);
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
        dv7.f(i).b(this, dv7.j2);
        dv7.f(i).b(this, dv7.h2);
        dv7.f(i).b(this, dv7.i2);
        dv7.f(i).b(this, dv7.g2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U = false;
        int i = this.n;
        ws3.q(i).v(this);
        dv7.f(i).n(this, dv7.j2);
        dv7.f(i).n(this, dv7.h2);
        dv7.f(i).n(this, dv7.i2);
        dv7.f(i).n(this, dv7.g2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        pub textSelectionHelper;
        if (getDisplayDocument() != null) {
            this.x.draw(canvas);
            int i = nwb.le;
            iwb iwbVar = this.r;
            int w0 = nwb.w0(i, iwbVar);
            int w02 = nwb.w0(nwb.me, iwbVar);
            int i2 = nwb.oe;
            int w03 = nwb.w0(i2, iwbVar);
            int w04 = nwb.w0(i2, iwbVar);
            int w05 = nwb.w0(nwb.ne, iwbVar);
            o6a o6aVar = this.y;
            o6aVar.f(w0, w02, w03, w04, w05);
            if (!l()) {
                canvas.save();
                canvas.translate(this.J, this.K);
                o6aVar.b(canvas);
                canvas.restore();
            }
            int w06 = nwb.w0(nwb.ee, iwbVar);
            TextPaint textPaint = this.w;
            textPaint.setColor(w06);
            if (this.N != null) {
                canvas.save();
                canvas.translate(bm.M(54.0f) + this.F, bm.M(6.0f) + this.K);
                this.N.draw(canvas);
                canvas.restore();
            }
            if (this.M != null) {
                textPaint.setColor(nwb.w0(nwb.G6, iwbVar));
                canvas.save();
                canvas.translate(bm.M(54.0f) + this.F, this.K - bm.M(16.0f));
                this.M.draw(canvas);
                canvas.restore();
            }
            dq9 dq9Var = this.P;
            if (dq9Var == null || (textSelectionHelper = dq9Var.a.getTextSelectionHelper()) == null || !textSelectionHelper.w() || !(getParent() instanceof RecyclerView)) {
                return;
            }
            ((RecyclerView) getParent()).getClass();
            int S = RecyclerView.S(this);
            if (S < 0 || S <= textSelectionHelper.p0 || S > textSelectionHelper.s0) {
                return;
            }
            canvas.drawRoundRect(bm.M(8.0f) + (this.I ? 0 : this.c), bm.M(2.0f), (getWidth() - (this.I ? this.c : 0)) - bm.M(8.0f), bm.M(64.0f), bm.M(8.0f), bm.M(8.0f), this.s);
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
        this.V.g(i6, i5, i3 - i, bm.M(66.0f));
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
        setMeasuredDimension(size, bm.M(66.0f) + this.V.h(i4, i3, size));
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
                    dq9 dq9Var = this.P;
                    if (dq9Var != null) {
                        vl0 vl0Var = this.a;
                        jq9 jq9Var = dq9Var.a;
                        ArrayList arrayList = jq9Var.u3;
                        mr9 mr9Var = (mr9) jq9Var.i4.remove(vl0Var.g);
                        if (mr9Var != null) {
                            mr9Var.b();
                        }
                        int indexOf = arrayList.indexOf(vl0Var);
                        if (indexOf >= 0) {
                            wo9 wo9Var = jq9Var.S3;
                            if (wo9Var != null) {
                                wo9Var.d();
                            }
                            arrayList.remove(indexOf);
                            jq9Var.h3.O(true);
                            wo9 wo9Var2 = jq9Var.S3;
                            if (wo9Var2 != null) {
                                wo9Var2.h();
                            }
                        }
                        jq9Var.q3.onContentChanged();
                    }
                } else if (this.Q != null) {
                    TLRPC.Document document = k() ? this.a.g.h : null;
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
                            hf4.H(i2).Z(document, this.Q, 1, 1);
                            this.S = (byte) 3;
                            radialProgress2.setIcon(getIconForCurrentState(), true, true);
                            invalidate();
                        } else if (b == 3) {
                            hf4.H(i2).g(document);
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
        pa7 pa7Var;
        if (!l() && (pa7Var = this.Q) != null) {
            o6a o6aVar = this.y;
            if (!o6aVar.e) {
                o6aVar.g(pa7Var.b0);
            }
        }
        if (l()) {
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
        String h0 = bm.h0(i, false, false);
        String str = this.O;
        if (str == null || !str.equals(h0)) {
            this.O = h0;
            float M = bm.M(16.0f);
            TextPaint textPaint = this.w;
            textPaint.setTextSize(M);
            this.N = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        invalidate();
    }

    @Override // fwb
    public final void updateColors() {
        RadialProgress2 radialProgress2;
        int i = nwb.lg;
        iwb iwbVar = this.r;
        this.s.setColor(nwb.w0(i, iwbVar));
        en9 en9Var = this.V;
        if (en9Var != null) {
            en9Var.a();
        }
        try {
            if (this.W && (radialProgress2 = this.x) != null) {
                radialProgress2.d = nwb.w0(nwb.se, iwbVar);
            }
            if (getBackground() instanceof po9) {
                ((po9) getBackground()).a(nwb.w0(nwb.d6, iwbVar));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // us3
    public final void m(long j, long j2) {
    }
}
