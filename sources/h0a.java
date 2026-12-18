// default package

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class h0a extends yz9 implements zv3 {
    public final TLRPC.Document c0;
    public final RadialProgress2 d0;
    public final ImageReceiver e0;
    public final Paint f0;
    public final TextPaint g0;
    public final TextPaint h0;
    public StaticLayout i0;
    public StaticLayout j0;
    public final int k0;
    public final int l0;
    public final int m0;
    public final int n0;
    public final RectF o0;
    public final boolean p0;
    public byte q0;
    public boolean r0;
    public boolean s0;
    public int t0;
    public final int u0;

    public h0a(d1a d1aVar, Rect rect, int i, TL_iv.pageBlockDocument pageblockdocument) {
        super(d1aVar, rect, i);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.e0 = imageReceiver;
        this.f0 = new Paint(1);
        this.g0 = new TextPaint(1);
        this.h0 = new TextPaint(1);
        int M = cm.M(16.0f);
        this.k0 = M;
        int M2 = cm.M(9.0f);
        int M3 = cm.M(42.0f);
        this.m0 = M3;
        this.n0 = cm.M(14.0f);
        this.o0 = new RectF();
        this.t0 = -1;
        TLRPC.Document s = d1aVar.s(pageblockdocument.document_id);
        this.c0 = s;
        int M4 = cm.M(10.0f) + d1aVar.S;
        this.l0 = M4;
        boolean b3 = ug7.b3(s);
        this.p0 = b3;
        this.u0 = bw3.q(d1aVar.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.d0 = radialProgress2;
        radialProgress2.setCircleRadius(M3 / 2);
        if (b3) {
            M = ((cm.M(86.0f) - M3) / 2) + M4;
            M2 = cm.M(10.0f) + ((cm.M(86.0f) - M3) / 2);
        }
        radialProgress2.o(M, M2, M + M3, M3 + M2);
        imageReceiver.p0(cm.M(6.0f));
        imageReceiver.C1 = true;
        if (b3) {
            TLRPC.PhotoSize x = kj4.x(s.thumbs, v18.q5, false, null, true);
            imageReceiver.h0(M4, cm.M(10.0f), cm.M(86.0f), cm.M(86.0f));
            imageReceiver.c0(x != null ? qy5.c(x, s) : null, "86_86", py5.i(s.thumbs), null, d1aVar.b, 1);
        }
        l0();
        m0(false);
    }

    @Override // zv3
    public final void F(boolean z) {
        m0(true);
    }

    @Override // yz9
    public final int J() {
        Rect rect = this.b;
        return cm.M(this.p0 ? 106.0f : 60.0f) + rect.top + rect.bottom;
    }

    @Override // yz9
    public final int K() {
        int i;
        int i2;
        boolean z = this.p0;
        d1a d1aVar = this.a;
        if (z) {
            i2 = cm.M(86.0f) + (this.l0 - d1aVar.S);
        } else {
            StaticLayout staticLayout = this.j0;
            if (staticLayout == null || staticLayout.getLineCount() <= 0) {
                i = 0;
            } else {
                StaticLayout staticLayout2 = this.j0;
                i = (int) Math.ceil(staticLayout2.getLineWidth(staticLayout2.getLineCount() - 1));
            }
            i2 = (this.k0 - d1aVar.S) + this.m0 + this.n0 + i;
        }
        Rect rect = this.b;
        return rect.left + i2 + rect.right;
    }

    @Override // yz9
    public final int L() {
        String C;
        String j0;
        TLRPC.Document document = this.c0;
        if (document == null) {
            j0 = "";
            C = "";
        } else {
            C = kj4.C(document);
            j0 = cm.j0(document.size, false, false);
        }
        int min = Math.min(this.c, Math.max(cm.M(220.0f), cm.M(48.0f) + (this.p0 ? cm.M(107.0f) : this.k0 + this.m0 + this.n0) + ((int) Math.ceil(Math.max(this.g0.measureText(C), this.h0.measureText(j0))))));
        Rect rect = this.b;
        return rect.left + min + rect.right;
    }

    @Override // zv3
    public final void S(String str) {
        this.d0.n(true, 1.0f);
        m0(true);
    }

    @Override // yz9
    public final void U() {
        View view = this.b0;
        ImageReceiver imageReceiver = this.e0;
        if (view != null) {
            this.d0.l(view);
            imageReceiver.o0(this.b0);
        }
        imageReceiver.H();
        m0(false);
    }

    @Override // yz9
    public final void W() {
        this.e0.J();
        bw3.q(this.a.a).v(this);
    }

    @Override // yz9
    public final void X(Canvas canvas) {
        Canvas canvas2;
        bf2 bf2Var;
        ve2 ve2Var;
        Drawable drawable;
        TLRPC.Document document = this.c0;
        if (document == null) {
            return;
        }
        if (this.t0 != j0()) {
            l0();
        }
        canvas.save();
        d1a d1aVar = this.a;
        canvas.translate(-d1aVar.S, 0.0f);
        boolean z = this.p0;
        int i = this.l0;
        if (!z || this.e0.g(canvas)) {
            canvas2 = canvas;
        } else {
            int u0 = j6c.u0(d1aVar.D() ? j6c.tc : j6c.re, d1aVar.D);
            Paint paint = this.f0;
            paint.setColor(u0);
            canvas2 = canvas;
            canvas2.drawRoundRect(i, cm.M(10.0f), cm.M(86.0f) + i, cm.M(96.0f), cm.M(6.0f), cm.M(6.0f), paint);
        }
        this.d0.draw(canvas2);
        this.g0.setColor(j6c.u0(d1aVar.D() ? j6c.qc : j6c.oe, d1aVar.D));
        this.h0.setColor(j6c.u0(d1aVar.D() ? j6c.dc : j6c.Yd, d1aVar.D));
        int M = z ? cm.M(97.0f) + i : this.k0 + this.m0 + this.n0;
        int M2 = cm.M(11.0f);
        int M3 = cm.M(2.0f) + this.i0.getHeight() + M2;
        canvas2.save();
        float f = M;
        canvas2.translate(f, M2);
        this.i0.draw(canvas2);
        canvas2.restore();
        canvas2.save();
        canvas2.translate(f, M3);
        this.j0.draw(canvas2);
        canvas2.restore();
        RectF rectF = this.o0;
        if (document == null || (bf2Var = d1aVar.E) == null || (ve2Var = d1aVar.F) == null || !ve2Var.U1(bf2Var)) {
            rectF.setEmpty();
        } else {
            if (d1aVar.D()) {
                f6c f6cVar = d1aVar.D;
                drawable = f6cVar != null ? f6cVar.getDrawable("drawableMsgOutMenu") : null;
                if (drawable == null) {
                    drawable = j6c.P0("drawableMsgOutMenu");
                }
            } else {
                drawable = j6c.W3;
            }
            int M4 = (this.t0 + this.b.right) - cm.M(32.0f);
            int M5 = cm.M(7.0f);
            drawable.setBounds(M4, M5, drawable.getIntrinsicWidth() + M4, drawable.getIntrinsicHeight() + M5);
            drawable.draw(canvas2);
            rectF.set(M4 - cm.M(8.0f), 0.0f, cm.M(8.0f) + drawable.getIntrinsicWidth() + M4, cm.M(54.0f));
        }
        canvas2.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0145  */
    @Override // yz9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z(MotionEvent motionEvent) {
        boolean z;
        bf2 bf2Var;
        ve2 ve2Var;
        float x = motionEvent.getX();
        d1a d1aVar = this.a;
        int i = d1aVar.S;
        int i2 = d1aVar.a;
        float f = x + i;
        float y = motionEvent.getY();
        boolean contains = this.o0.contains(f, y);
        if (motionEvent.getActionMasked() == 0 && contains) {
            this.s0 = true;
            return true;
        }
        boolean z2 = this.s0;
        TLRPC.Document document = this.c0;
        if (z2) {
            if (motionEvent.getActionMasked() == 2 && !contains) {
                this.s0 = false;
                return true;
            }
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                boolean z3 = motionEvent.getActionMasked() == 1 && contains;
                this.s0 = false;
                if (z3 && document != null && document != null && (bf2Var = d1aVar.E) != null && (ve2Var = d1aVar.F) != null && ve2Var.U1(bf2Var)) {
                    View view = this.b0;
                    if (view != null) {
                        view.playSoundEffect(0);
                    }
                    d1aVar.F.D(d1aVar.E, document, G());
                }
                return true;
            }
        }
        boolean z4 = this.p0;
        if (f >= (z4 ? this.l0 : this.k0) && f <= this.t0 - cm.M(12.0f) && y >= cm.M(10.0f)) {
            if (y <= cm.M(z4 ? 96.0f : 53.0f)) {
                z = true;
                if (motionEvent.getActionMasked() != 0 && z) {
                    this.r0 = true;
                    return true;
                }
                if (motionEvent.getActionMasked() == 1 || !this.r0) {
                    if (motionEvent.getActionMasked() == 3) {
                        this.r0 = false;
                    }
                    return this.r0;
                }
                this.r0 = false;
                if (z) {
                    View view2 = this.b0;
                    if (view2 != null) {
                        view2.playSoundEffect(0);
                    }
                    byte b = this.q0;
                    if (b == 0) {
                        View view3 = this.b0;
                        Activity activity = null;
                        Context context = view3 == null ? null : view3.getContext();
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
                        Activity activity2 = activity;
                        File k0 = k0();
                        if (activity2 != null && k0 != null) {
                            cm.v2(k0, kj4.C(document), document.mime_type, activity2, d1aVar.D, false);
                        }
                    } else {
                        RadialProgress2 radialProgress2 = this.d0;
                        if (b == 1 && document != null) {
                            kj4.H(i2).Z(document, d1aVar.b, 1, 1);
                            this.q0 = (byte) 2;
                            radialProgress2.setIcon(3, true, true);
                        } else if (b == 2 && document != null) {
                            kj4.H(i2).g(document);
                            this.q0 = (byte) 1;
                            radialProgress2.setIcon(2, false, true);
                        }
                    }
                    View view4 = this.b0;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
                return true;
            }
        }
        z = false;
        if (motionEvent.getActionMasked() != 0) {
        }
        if (motionEvent.getActionMasked() == 1) {
        }
        if (motionEvent.getActionMasked() == 3) {
        }
        return this.r0;
    }

    @Override // zv3
    public final int getObserverTag() {
        return this.u0;
    }

    @Override // zv3
    public final void i(long j, long j2) {
        this.d0.n(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
        if (this.q0 != 2) {
            m0(true);
        }
    }

    public final int j0() {
        d1a d1aVar = this.a;
        int i = d1aVar.C;
        int i2 = this.c;
        if (i > 0) {
            Rect rect = this.b;
            i2 = Math.min(i2, Math.max(0, (i - rect.left) - rect.right));
        }
        return i2 + d1aVar.S + d1aVar.T;
    }

    public final File k0() {
        TLRPC.Document document = this.c0;
        if (document == null) {
            return null;
        }
        d1a d1aVar = this.a;
        kj4.H(d1aVar.a);
        File L = kj4.L(document, null, false, true);
        if (L != null && L.exists()) {
            return L;
        }
        kj4.H(d1aVar.a);
        return kj4.L(document, null, true, true);
    }

    public final void l0() {
        int i;
        int i2;
        this.t0 = j0();
        if (this.p0) {
            i = cm.M(97.0f);
            i2 = this.l0;
        } else {
            i = this.k0 + this.m0;
            i2 = this.n0;
        }
        int d = y40.d(48.0f, this.t0 - (i + i2), cm.M(40.0f));
        d1a d1aVar = this.a;
        float M = cm.M(d1aVar.M - 1);
        TextPaint textPaint = this.g0;
        le9.p(textPaint, M);
        this.h0.setTextSize(cm.M(d1aVar.M - 3));
        TLRPC.Document document = this.c0;
        CharSequence ellipsize = TextUtils.ellipsize(document == null ? "" : kj4.C(document), textPaint, d, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.i0 = new StaticLayout(ellipsize, this.g0, d, alignment, 1.0f, 0.0f, false);
        this.j0 = new StaticLayout(document != null ? cm.j0(document.size, false, false) : "", this.h0, d, alignment, 1.0f, 0.0f, false);
    }

    public final void m0(boolean z) {
        d1a d1aVar = this.a;
        boolean z2 = this.p0;
        RadialProgress2 radialProgress2 = this.d0;
        if (z2) {
            radialProgress2.f(j6c.We, j6c.Xe, j6c.Ye, j6c.Ze);
            radialProgress2.d = j6c.u0(j6c.Sd, d1aVar.D);
        } else {
            radialProgress2.f(d1aVar.D() ? j6c.yc : j6c.Te, d1aVar.D() ? j6c.zc : j6c.Ue, d1aVar.D() ? j6c.Ab : j6c.fd, d1aVar.D() ? j6c.Bb : j6c.gd);
            radialProgress2.d = j6c.u0(d1aVar.D() ? j6c.oc : j6c.me, d1aVar.D);
        }
        String s = kj4.s(null, this.c0);
        File k0 = k0();
        if (k0 != null && k0.exists()) {
            bw3.q(d1aVar.a).v(this);
            this.q0 = (byte) 0;
            radialProgress2.setIcon(z2 ? 4 : 5, false, z);
        } else if (TextUtils.isEmpty(s)) {
            radialProgress2.setIcon(4, false, z);
        } else {
            bw3.q(d1aVar.a).a(s, null, this);
            if (kj4.H(d1aVar.a).U(s)) {
                this.q0 = (byte) 2;
                Float s2 = py5.z().s(s);
                radialProgress2.n(z, s2 != null ? s2.floatValue() : 0.0f);
                radialProgress2.setIcon(3, true, z);
            } else {
                this.q0 = (byte) 1;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            }
        }
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // zv3
    public final void n(long j, long j2) {
    }
}
