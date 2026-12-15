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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class ht9 extends ys9 implements it3 {
    public final TLRPC.Document Z;
    public final RadialProgress2 a0;
    public final ImageReceiver b0;
    public final Paint c0;
    public final TextPaint d0;
    public final TextPaint e0;
    public StaticLayout f0;
    public StaticLayout g0;
    public final int h0;
    public final int i0;
    public final int j0;
    public final int k0;
    public final RectF l0;
    public final boolean m0;
    public byte n0;
    public boolean o0;
    public boolean p0;
    public int q0;
    public final int r0;

    public ht9(cu9 cu9Var, Rect rect, int i, TL_iv.pageBlockDocument pageblockdocument) {
        super(cu9Var, rect, i);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b0 = imageReceiver;
        this.c0 = new Paint(1);
        this.d0 = new TextPaint(1);
        this.e0 = new TextPaint(1);
        int M = bm.M(16.0f);
        this.h0 = M;
        int M2 = bm.M(9.0f);
        int M3 = bm.M(42.0f);
        this.j0 = M3;
        this.k0 = bm.M(14.0f);
        this.l0 = new RectF();
        this.q0 = -1;
        TLRPC.Document s = cu9Var.s(pageblockdocument.document_id);
        this.Z = s;
        int M4 = bm.M(10.0f) + cu9Var.S;
        this.i0 = M4;
        boolean Y2 = ab7.Y2(s);
        this.m0 = Y2;
        this.r0 = kt3.q(cu9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.a0 = radialProgress2;
        radialProgress2.setCircleRadius(M3 / 2);
        if (Y2) {
            M = ((bm.M(86.0f) - M3) / 2) + M4;
            M2 = bm.M(10.0f) + ((bm.M(86.0f) - M3) / 2);
        }
        radialProgress2.o(M, M2, M + M3, M3 + M2);
        imageReceiver.q0(bm.M(6.0f));
        imageReceiver.A1 = true;
        if (Y2) {
            TLRPC.PhotoSize x = wf4.x(s.thumbs, rv7.q5, false, null, true);
            imageReceiver.i0(M4, bm.M(10.0f), bm.M(86.0f), bm.M(86.0f));
            imageReceiver.d0(x != null ? st5.c(x, s) : null, "86_86", rt5.i(s.thumbs), null, cu9Var.b, 1);
        }
        l0();
        m0(false);
    }

    @Override // it3
    public final void C(boolean z) {
        m0(true);
    }

    @Override // ys9
    public final int J() {
        Rect rect = this.b;
        return bm.M(this.m0 ? 106.0f : 60.0f) + rect.top + rect.bottom;
    }

    @Override // ys9
    public final int K() {
        int i;
        int i2;
        boolean z = this.m0;
        cu9 cu9Var = this.a;
        if (z) {
            i2 = bm.M(86.0f) + (this.i0 - cu9Var.S);
        } else {
            StaticLayout staticLayout = this.g0;
            if (staticLayout == null || staticLayout.getLineCount() <= 0) {
                i = 0;
            } else {
                StaticLayout staticLayout2 = this.g0;
                i = (int) Math.ceil(staticLayout2.getLineWidth(staticLayout2.getLineCount() - 1));
            }
            i2 = (this.h0 - cu9Var.S) + this.j0 + this.k0 + i;
        }
        Rect rect = this.b;
        return rect.left + i2 + rect.right;
    }

    @Override // ys9
    public final int L() {
        String C;
        String j0;
        TLRPC.Document document = this.Z;
        if (document == null) {
            j0 = "";
            C = "";
        } else {
            C = wf4.C(document);
            j0 = bm.j0(document.size, false, false);
        }
        int min = Math.min(this.c, Math.max(bm.M(220.0f), bm.M(48.0f) + (this.m0 ? bm.M(107.0f) : this.h0 + this.j0 + this.k0) + ((int) Math.ceil(Math.max(this.d0.measureText(C), this.e0.measureText(j0))))));
        Rect rect = this.b;
        return rect.left + min + rect.right;
    }

    @Override // it3
    public final void O(String str) {
        this.a0.n(true, 1.0f);
        m0(true);
    }

    @Override // ys9
    public final void U() {
        View view = this.Y;
        ImageReceiver imageReceiver = this.b0;
        if (view != null) {
            this.a0.l(view);
            imageReceiver.p0(this.Y);
        }
        imageReceiver.I();
        m0(false);
    }

    @Override // ys9
    public final void W() {
        this.b0.K();
        kt3.q(this.a.a).v(this);
    }

    @Override // ys9
    public final void X(Canvas canvas) {
        yd2 yd2Var;
        sd2 sd2Var;
        Drawable drawable;
        TLRPC.Document document = this.Z;
        if (document == null) {
            return;
        }
        if (this.q0 != j0()) {
            l0();
        }
        canvas.save();
        cu9 cu9Var = this.a;
        canvas.translate(-cu9Var.S, 0.0f);
        boolean z = this.m0;
        int i = this.i0;
        if (z && !this.b0.h(canvas, null)) {
            int u0 = cyb.u0(cu9Var.D() ? cyb.tc : cyb.re, cu9Var.D);
            Paint paint = this.c0;
            paint.setColor(u0);
            canvas.drawRoundRect(i, bm.M(10.0f), bm.M(86.0f) + i, bm.M(96.0f), bm.M(6.0f), bm.M(6.0f), paint);
        }
        this.a0.draw(canvas);
        this.d0.setColor(cyb.u0(cu9Var.D() ? cyb.qc : cyb.oe, cu9Var.D));
        this.e0.setColor(cyb.u0(cu9Var.D() ? cyb.dc : cyb.Yd, cu9Var.D));
        int M = z ? bm.M(97.0f) + i : this.h0 + this.j0 + this.k0;
        int M2 = bm.M(11.0f);
        int M3 = bm.M(2.0f) + this.f0.getHeight() + M2;
        canvas.save();
        float f = M;
        canvas.translate(f, M2);
        this.f0.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(f, M3);
        this.g0.draw(canvas);
        canvas.restore();
        RectF rectF = this.l0;
        if (document == null || (yd2Var = cu9Var.E) == null || (sd2Var = cu9Var.F) == null || !sd2Var.k2(yd2Var)) {
            rectF.setEmpty();
        } else {
            if (cu9Var.D()) {
                yxb yxbVar = cu9Var.D;
                drawable = yxbVar != null ? yxbVar.getDrawable("drawableMsgOutMenu") : null;
                if (drawable == null) {
                    drawable = cyb.P0("drawableMsgOutMenu");
                }
            } else {
                drawable = cyb.W3;
            }
            int M4 = (this.q0 + this.b.right) - bm.M(32.0f);
            int M5 = bm.M(7.0f);
            drawable.setBounds(M4, M5, drawable.getIntrinsicWidth() + M4, drawable.getIntrinsicHeight() + M5);
            drawable.draw(canvas);
            rectF.set(M4 - bm.M(8.0f), 0.0f, bm.M(8.0f) + drawable.getIntrinsicWidth() + M4, bm.M(54.0f));
        }
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0145  */
    @Override // ys9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z(MotionEvent motionEvent) {
        boolean z;
        yd2 yd2Var;
        sd2 sd2Var;
        float x = motionEvent.getX();
        cu9 cu9Var = this.a;
        int i = cu9Var.S;
        int i2 = cu9Var.a;
        float f = x + i;
        float y = motionEvent.getY();
        boolean contains = this.l0.contains(f, y);
        if (motionEvent.getActionMasked() == 0 && contains) {
            this.p0 = true;
            return true;
        }
        boolean z2 = this.p0;
        TLRPC.Document document = this.Z;
        if (z2) {
            if (motionEvent.getActionMasked() == 2 && !contains) {
                this.p0 = false;
                return true;
            }
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                boolean z3 = motionEvent.getActionMasked() == 1 && contains;
                this.p0 = false;
                if (z3 && document != null && document != null && (yd2Var = cu9Var.E) != null && (sd2Var = cu9Var.F) != null && sd2Var.k2(yd2Var)) {
                    View view = this.Y;
                    if (view != null) {
                        view.playSoundEffect(0);
                    }
                    cu9Var.F.J(cu9Var.E, document, G());
                }
                return true;
            }
        }
        boolean z4 = this.m0;
        if (f >= (z4 ? this.i0 : this.h0) && f <= this.q0 - bm.M(12.0f) && y >= bm.M(10.0f)) {
            if (y <= bm.M(z4 ? 96.0f : 53.0f)) {
                z = true;
                if (motionEvent.getActionMasked() != 0 && z) {
                    this.o0 = true;
                    return true;
                }
                if (motionEvent.getActionMasked() == 1 || !this.o0) {
                    if (motionEvent.getActionMasked() == 3) {
                        this.o0 = false;
                    }
                    return this.o0;
                }
                this.o0 = false;
                if (z) {
                    View view2 = this.Y;
                    if (view2 != null) {
                        view2.playSoundEffect(0);
                    }
                    byte b = this.n0;
                    if (b == 0) {
                        View view3 = this.Y;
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
                            bm.v2(k0, wf4.C(document), document.mime_type, activity2, cu9Var.D, false);
                        }
                    } else {
                        RadialProgress2 radialProgress2 = this.a0;
                        if (b == 1 && document != null) {
                            wf4.H(i2).Z(document, cu9Var.b, 1, 1);
                            this.n0 = (byte) 2;
                            radialProgress2.setIcon(3, true, true);
                        } else if (b == 2 && document != null) {
                            wf4.H(i2).g(document);
                            this.n0 = (byte) 1;
                            radialProgress2.setIcon(2, false, true);
                        }
                    }
                    View view4 = this.Y;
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
        return this.o0;
    }

    @Override // it3
    public final int getObserverTag() {
        return this.r0;
    }

    @Override // it3
    public final void i(long j, long j2) {
        this.a0.n(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
        if (this.n0 != 2) {
            m0(true);
        }
    }

    public final int j0() {
        cu9 cu9Var = this.a;
        int i = cu9Var.C;
        int i2 = this.c;
        if (i > 0) {
            Rect rect = this.b;
            i2 = Math.min(i2, Math.max(0, (i - rect.left) - rect.right));
        }
        return i2 + cu9Var.S + cu9Var.T;
    }

    public final File k0() {
        TLRPC.Document document = this.Z;
        if (document == null) {
            return null;
        }
        cu9 cu9Var = this.a;
        wf4.H(cu9Var.a);
        File L = wf4.L(document, null, false, true);
        if (L != null && L.exists()) {
            return L;
        }
        wf4.H(cu9Var.a);
        return wf4.L(document, null, true, true);
    }

    public final void l0() {
        int i;
        int i2;
        this.q0 = j0();
        if (this.m0) {
            i = bm.M(97.0f);
            i2 = this.i0;
        } else {
            i = this.h0 + this.j0;
            i2 = this.k0;
        }
        int d = o40.d(48.0f, this.q0 - (i + i2), bm.M(40.0f));
        cu9 cu9Var = this.a;
        float M = bm.M(cu9Var.M - 1);
        TextPaint textPaint = this.d0;
        ps9.o(textPaint, M);
        this.e0.setTextSize(bm.M(cu9Var.M - 3));
        TLRPC.Document document = this.Z;
        CharSequence ellipsize = TextUtils.ellipsize(document == null ? "" : wf4.C(document), textPaint, d, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.f0 = new StaticLayout(ellipsize, this.d0, d, alignment, 1.0f, 0.0f, false);
        this.g0 = new StaticLayout(document != null ? bm.j0(document.size, false, false) : "", this.e0, d, alignment, 1.0f, 0.0f, false);
    }

    public final void m0(boolean z) {
        cu9 cu9Var = this.a;
        boolean z2 = this.m0;
        RadialProgress2 radialProgress2 = this.a0;
        if (z2) {
            radialProgress2.f(cyb.We, cyb.Xe, cyb.Ye, cyb.Ze);
            radialProgress2.d = cyb.u0(cyb.Sd, cu9Var.D);
        } else {
            radialProgress2.f(cu9Var.D() ? cyb.yc : cyb.Te, cu9Var.D() ? cyb.zc : cyb.Ue, cu9Var.D() ? cyb.Ab : cyb.fd, cu9Var.D() ? cyb.Bb : cyb.gd);
            radialProgress2.d = cyb.u0(cu9Var.D() ? cyb.oc : cyb.me, cu9Var.D);
        }
        String s = wf4.s(null, this.Z);
        File k0 = k0();
        if (k0 != null && k0.exists()) {
            kt3.q(cu9Var.a).v(this);
            this.n0 = (byte) 0;
            radialProgress2.setIcon(z2 ? 4 : 5, false, z);
        } else if (TextUtils.isEmpty(s)) {
            radialProgress2.setIcon(4, false, z);
        } else {
            kt3.q(cu9Var.a).a(s, null, this);
            if (wf4.H(cu9Var.a).U(s)) {
                this.n0 = (byte) 2;
                Float s2 = rt5.z().s(s);
                radialProgress2.n(z, s2 != null ? s2.floatValue() : 0.0f);
                radialProgress2.setIcon(3, true, z);
            } else {
                this.n0 = (byte) 1;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            }
        }
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // it3
    public final void m(long j, long j2) {
    }
}
