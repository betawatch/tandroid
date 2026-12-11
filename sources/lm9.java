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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class lm9 extends mm9 implements bwb, kub, wm9, nu7, ss3 {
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
    public wp9 P;
    public ca7 Q;
    public TLRPC.Document R;
    public byte S;
    public boolean T;
    public boolean U;
    public final vm9 V;
    public boolean W;
    public final int n;
    public final ewb r;
    public final Paint s;
    public final TextPaint w;
    public final RadialProgress2 x;
    public final i6a y;

    public lm9(int i, ewb ewbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new TextPaint(1);
        this.F = am.M(16.0f);
        int M = am.M(10.0f);
        this.G = M;
        int M2 = am.M(44.0f);
        this.H = M2;
        this.n = i;
        this.r = ewbVar;
        setWillNotDraw(false);
        this.E = us3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, ewbVar);
        this.x = radialProgress2;
        radialProgress2.setCircleRadius(am.M(24.0f));
        int i2 = this.F;
        radialProgress2.p(i2, M, i2 + M2, M2 + M);
        i6a i6aVar = new i6a(this);
        this.y = i6aVar;
        i6aVar.h = new q79(this, (byte) 4);
        setMinimumHeight(am.M(66.0f));
        vm9 vm9Var = new vm9(context, ewbVar, new tf8(this, (byte) 12));
        this.V = vm9Var;
        addView(vm9Var.a, b1f.e(-2, -2, 51));
        updateColors();
    }

    private TLRPC.Document getDisplayDocument() {
        w57 w57Var;
        wl0 wl0Var = this.a;
        if (wl0Var == null || (w57Var = wl0Var.g) == null) {
            return null;
        }
        TLRPC.Document document = w57Var.h;
        return document != null ? document : w57Var.i;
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

    @Override // ss3
    public final void C(boolean z) {
        o(true);
    }

    @Override // ss3
    public final void O(String str) {
        this.x.o(true, 1.0f);
        o(true);
    }

    @Override // wm9
    public final boolean a(int i, int i2) {
        return this.V.f(i, i2);
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.lg));
    }

    @Override // wm9
    public final void b() {
        this.V.i();
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ca7 ca7Var;
        ca7 ca7Var2 = this.Q;
        if (ca7Var2 == null || i2 != this.n) {
            return;
        }
        if (i == ru7.j2 || i == ru7.h2 || i == ru7.i2) {
            o(true);
            return;
        }
        if (i == ru7.g2) {
            if (ca7Var2.f1() != ((Integer) objArr[0]).intValue() || (ca7Var = MediaController.y().v0) == null) {
                return;
            }
            ca7 ca7Var3 = this.Q;
            ca7Var3.b0 = ca7Var.b0;
            ca7Var3.i0 = ca7Var.i0;
            ca7Var3.j0 = ca7Var.j0;
            p();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.V.c(canvas);
    }

    @Override // mm9
    public final void e(int i) {
        int M = am.M(16.0f);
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

    @Override // wm9
    public pn9 getCaptionEditText() {
        return this.V.a;
    }

    @Override // ss3
    public int getObserverTag() {
        return this.E;
    }

    @Override // wm9
    public wl0 getRow() {
        return this.a;
    }

    @Override // ss3
    public final void h(long j, long j2) {
        this.x.o(true, Math.min(1.0f, j2 <= 0 ? 0.0f : j / j2));
        if (this.S != 3) {
            o(true);
        }
    }

    public final void i(wl0 wl0Var, wp9 wp9Var) {
        w57 w57Var;
        this.a = wl0Var;
        this.P = wp9Var;
        if (wl0Var != null && wl0Var.g == null) {
            wl0Var.g = new w57();
        }
        this.I = jh6.a0;
        c(wl0Var);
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
            long e = djc.h(i).e();
            peer.user_id = e;
            tL_peerUser.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = displayDocument;
            tL_message.flags |= 768;
            wl0 wl0Var2 = this.a;
            if (wl0Var2 != null && (w57Var = wl0Var2.g) != null && !TextUtils.isEmpty(w57Var.e)) {
                tL_message.attachPath = this.a.g.e;
            }
            this.Q = new ca7(i, tL_message, false, true);
        }
        n();
        if (this.U) {
            o(false);
        }
        requestLayout();
        invalidate();
    }

    @Override // kub
    public final void j(ArrayList arrayList) {
        this.V.e(arrayList);
    }

    public final boolean k() {
        w57 w57Var;
        wl0 wl0Var = this.a;
        return (wl0Var == null || (w57Var = wl0Var.g) == null || !w57Var.b()) ? false : true;
    }

    public final boolean l() {
        w57 w57Var;
        wl0 wl0Var = this.a;
        return (wl0Var == null || (w57Var = wl0Var.g) == null || !w57Var.a()) ? false : true;
    }

    public final void n() {
        int M = am.M(50.0f) + this.F;
        int i = this.H;
        this.J = M + i;
        this.L = Math.max(0, (((getMeasuredWidth() > 0 ? getMeasuredWidth() : am.q.x) - this.J) - am.M(16.0f)) - (this.I ? this.c : 0));
        ca7 ca7Var = this.Q;
        String x1 = ca7Var != null ? ca7Var.x1(false) : g() != null ? g().performer : null;
        ca7 ca7Var2 = this.Q;
        String z1 = ca7Var2 != null ? ca7Var2.z1(false) : g() != null ? g().title : null;
        boolean isEmpty = TextUtils.isEmpty(z1);
        int i2 = this.G;
        if (isEmpty && TextUtils.isEmpty(x1)) {
            this.M = null;
            this.K = ((i - am.M(30.0f)) / 2) + i2;
        } else {
            SpannableStringBuilder spannableStringBuilder = (TextUtils.isEmpty(z1) || TextUtils.isEmpty(x1)) ? !TextUtils.isEmpty(z1) ? new SpannableStringBuilder(z1) : new SpannableStringBuilder(x1) : new SpannableStringBuilder(ah4.p(x1, " - ", z1));
            if (!TextUtils.isEmpty(x1)) {
                spannableStringBuilder.setSpan(new dgc(am.o()), 0, x1.length(), 18);
            }
            float M2 = am.M(16.0f);
            TextPaint textPaint = this.w;
            textPaint.setTextSize(M2);
            this.M = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, textPaint, this.L, TextUtils.TruncateAt.END), textPaint, am.M(50.0f) + this.L, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.K = am.M(11.0f) + ((i - am.M(30.0f)) / 2) + i2;
        }
        this.y.h(this.L, am.M(30.0f));
    }

    public final void o(boolean z) {
        File L;
        w57 w57Var;
        int i = jwb.Ze;
        int i2 = jwb.af;
        int i3 = jwb.ld;
        int i4 = jwb.md;
        RadialProgress2 radialProgress2 = this.x;
        radialProgress2.g(i, i2, i3, i4);
        radialProgress2.d = jwb.w0(jwb.se, this.r);
        this.W = true;
        boolean l = l();
        int i5 = this.n;
        if (l) {
            us3.q(i5).v(this);
            radialProgress2.o(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            p();
            return;
        }
        TLRPC.Document document = k() ? this.a.g.h : null;
        String s = gf4.s(null, document);
        wl0 wl0Var = this.a;
        boolean z2 = (wl0Var == null || (w57Var = wl0Var.g) == null || TextUtils.isEmpty(w57Var.e) || !new File(this.a.g.e).exists()) ? false : true;
        if (document == null) {
            L = null;
        } else {
            gf4.H(i5);
            L = gf4.L(document, null, true, true);
        }
        boolean z3 = z2 || (L != null && L.exists());
        if (TextUtils.isEmpty(s)) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z3) {
            us3.q(i5).v(this);
            this.S = (!MediaController.y().I(this.Q) || MediaController.y().H()) ? (byte) 0 : (byte) 1;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            us3.q(i5).a(s, null, this);
            if (gf4.H(i5).U(s)) {
                this.S = (byte) 3;
                Float s2 = us5.z().s(s);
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
        ru7.f(i).b(this, ru7.j2);
        ru7.f(i).b(this, ru7.h2);
        ru7.f(i).b(this, ru7.i2);
        ru7.f(i).b(this, ru7.g2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U = false;
        int i = this.n;
        us3.q(i).v(this);
        ru7.f(i).n(this, ru7.j2);
        ru7.f(i).n(this, ru7.h2);
        ru7.f(i).n(this, ru7.i2);
        ru7.f(i).n(this, ru7.g2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        lub textSelectionHelper;
        if (getDisplayDocument() != null) {
            this.x.draw(canvas);
            int i = jwb.le;
            ewb ewbVar = this.r;
            int w0 = jwb.w0(i, ewbVar);
            int w02 = jwb.w0(jwb.me, ewbVar);
            int i2 = jwb.oe;
            int w03 = jwb.w0(i2, ewbVar);
            int w04 = jwb.w0(i2, ewbVar);
            int w05 = jwb.w0(jwb.ne, ewbVar);
            i6a i6aVar = this.y;
            i6aVar.f(w0, w02, w03, w04, w05);
            if (!l()) {
                canvas.save();
                canvas.translate(this.J, this.K);
                i6aVar.b(canvas);
                canvas.restore();
            }
            int w06 = jwb.w0(jwb.ee, ewbVar);
            TextPaint textPaint = this.w;
            textPaint.setColor(w06);
            if (this.N != null) {
                canvas.save();
                canvas.translate(am.M(54.0f) + this.F, am.M(6.0f) + this.K);
                this.N.draw(canvas);
                canvas.restore();
            }
            if (this.M != null) {
                textPaint.setColor(jwb.w0(jwb.G6, ewbVar));
                canvas.save();
                canvas.translate(am.M(54.0f) + this.F, this.K - am.M(16.0f));
                this.M.draw(canvas);
                canvas.restore();
            }
            wp9 wp9Var = this.P;
            if (wp9Var == null || (textSelectionHelper = wp9Var.a.getTextSelectionHelper()) == null || !textSelectionHelper.w() || !(getParent() instanceof RecyclerView)) {
                return;
            }
            ((RecyclerView) getParent()).getClass();
            int S = RecyclerView.S(this);
            if (S < 0 || S <= textSelectionHelper.p0 || S > textSelectionHelper.s0) {
                return;
            }
            canvas.drawRoundRect(am.M(8.0f) + (this.I ? 0 : this.c), am.M(2.0f), (getWidth() - (this.I ? this.c : 0)) - am.M(8.0f), am.M(64.0f), am.M(8.0f), am.M(8.0f), this.s);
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
        this.V.g(i6, i5, i3 - i, am.M(66.0f));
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
        setMeasuredDimension(size, am.M(66.0f) + this.V.h(i4, i3, size));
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
                    wp9 wp9Var = this.P;
                    if (wp9Var != null) {
                        wl0 wl0Var = this.a;
                        cq9 cq9Var = wp9Var.a;
                        ArrayList arrayList = cq9Var.u3;
                        fr9 fr9Var = (fr9) cq9Var.i4.remove(wl0Var.g);
                        if (fr9Var != null) {
                            fr9Var.b();
                        }
                        int indexOf = arrayList.indexOf(wl0Var);
                        if (indexOf >= 0) {
                            oo9 oo9Var = cq9Var.S3;
                            if (oo9Var != null) {
                                oo9Var.d();
                            }
                            arrayList.remove(indexOf);
                            cq9Var.h3.O(true);
                            oo9 oo9Var2 = cq9Var.S3;
                            if (oo9Var2 != null) {
                                oo9Var2.h();
                            }
                        }
                        cq9Var.q3.onContentChanged();
                    }
                } else if (this.Q != null) {
                    TLRPC.Document document = k() ? this.a.g.h : null;
                    byte b = this.S;
                    RadialProgress2 radialProgress2 = this.x;
                    if (b == 0) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(this.Q);
                        if (MediaController.y().n0(arrayList2, this.Q, 0L, false, null, 0L)) {
                            this.S = (byte) 1;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    } else if (b != 1) {
                        int i2 = this.n;
                        if (b == 2) {
                            radialProgress2.o(false, 0.0f);
                            gf4.H(i2).Z(document, this.Q, 1, 1);
                            this.S = (byte) 3;
                            radialProgress2.setIcon(getIconForCurrentState(), true, true);
                            invalidate();
                        } else if (b == 3) {
                            gf4.H(i2).g(document);
                            this.S = (byte) 2;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    } else if (MediaController.y().Q(this.Q, true)) {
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
        ca7 ca7Var;
        if (!l() && (ca7Var = this.Q) != null) {
            i6a i6aVar = this.y;
            if (!i6aVar.e) {
                i6aVar.g(ca7Var.b0);
            }
        }
        if (l()) {
            if (g() != null) {
                d = g().duration;
                i = (int) d;
            }
            i = 0;
        } else if (this.Q == null || !MediaController.y().I(this.Q)) {
            TLRPC.TL_documentAttributeAudio g = g();
            if (g != null) {
                d = g.duration;
                i = (int) d;
            }
            i = 0;
        } else {
            i = this.Q.i0;
        }
        String h0 = am.h0(i, false, false);
        String str = this.O;
        if (str == null || !str.equals(h0)) {
            this.O = h0;
            float M = am.M(16.0f);
            TextPaint textPaint = this.w;
            textPaint.setTextSize(M);
            this.N = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        invalidate();
    }

    @Override // bwb
    public final void updateColors() {
        RadialProgress2 radialProgress2;
        int i = jwb.lg;
        ewb ewbVar = this.r;
        this.s.setColor(jwb.w0(i, ewbVar));
        vm9 vm9Var = this.V;
        if (vm9Var != null) {
            vm9Var.a();
        }
        try {
            if (this.W && (radialProgress2 = this.x) != null) {
                radialProgress2.d = jwb.w0(jwb.se, ewbVar);
            }
            if (getBackground() instanceof ho9) {
                ((ho9) getBackground()).a(jwb.w0(jwb.d6, ewbVar));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // ss3
    public final void m(long j, long j2) {
    }
}
