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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class bo9 extends sn9 implements wq3 {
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

    public bo9(wo9 wo9Var, Rect rect, int i, TL_iv.pageBlockDocument pageblockdocument) {
        super(wo9Var, rect, i);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b0 = imageReceiver;
        this.c0 = new Paint(1);
        this.d0 = new TextPaint(1);
        this.e0 = new TextPaint(1);
        int M = hl.M(16.0f);
        this.h0 = M;
        int M2 = hl.M(9.0f);
        int M3 = hl.M(42.0f);
        this.j0 = M3;
        this.k0 = hl.M(14.0f);
        this.l0 = new RectF();
        this.q0 = -1;
        TLRPC.Document s = wo9Var.s(pageblockdocument.document_id);
        this.Z = s;
        int M4 = hl.M(10.0f) + wo9Var.S;
        this.i0 = M4;
        boolean W2 = a77.W2(s);
        this.m0 = W2;
        this.r0 = yq3.q(wo9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.a0 = radialProgress2;
        radialProgress2.setCircleRadius(M3 / 2);
        if (W2) {
            M = ((hl.M(86.0f) - M3) / 2) + M4;
            M2 = hl.M(10.0f) + ((hl.M(86.0f) - M3) / 2);
        }
        radialProgress2.p(M, M2, M + M3, M3 + M2);
        imageReceiver.q0(hl.M(6.0f));
        imageReceiver.A1 = true;
        if (W2) {
            TLRPC.PhotoSize x = zc4.x(s.thumbs, lq7.q5, false, null, true);
            imageReceiver.i0(M4, hl.M(10.0f), hl.M(86.0f), hl.M(86.0f));
            imageReceiver.d0(x != null ? mp5.c(x, s) : null, "86_86", lp5.i(s.thumbs), null, wo9Var.b, 1);
        }
        l0();
        m0(false);
    }

    @Override // wq3
    public final void A(boolean z) {
        m0(true);
    }

    @Override // sn9
    public final int J() {
        Rect rect = this.b;
        return hl.M(this.m0 ? 106.0f : 60.0f) + rect.top + rect.bottom;
    }

    @Override // sn9
    public final int K() {
        int i;
        int i2;
        boolean z = this.m0;
        wo9 wo9Var = this.a;
        if (z) {
            i2 = hl.M(86.0f) + (this.i0 - wo9Var.S);
        } else {
            StaticLayout staticLayout = this.g0;
            if (staticLayout == null || staticLayout.getLineCount() <= 0) {
                i = 0;
            } else {
                StaticLayout staticLayout2 = this.g0;
                i = (int) Math.ceil(staticLayout2.getLineWidth(staticLayout2.getLineCount() - 1));
            }
            i2 = (this.h0 - wo9Var.S) + this.j0 + this.k0 + i;
        }
        Rect rect = this.b;
        return rect.left + i2 + rect.right;
    }

    @Override // sn9
    public final int L() {
        String C;
        String j0;
        TLRPC.Document document = this.Z;
        if (document == null) {
            j0 = "";
            C = "";
        } else {
            C = zc4.C(document);
            j0 = hl.j0(document.size, false, false);
        }
        int min = Math.min(this.c, Math.max(hl.M(220.0f), hl.M(48.0f) + (this.m0 ? hl.M(107.0f) : this.h0 + this.j0 + this.k0) + ((int) Math.ceil(Math.max(this.d0.measureText(C), this.e0.measureText(j0))))));
        Rect rect = this.b;
        return rect.left + min + rect.right;
    }

    @Override // wq3
    public final void M(String str) {
        this.a0.o(true, 1.0f);
        m0(true);
    }

    @Override // sn9
    public final void U() {
        View view = this.Y;
        ImageReceiver imageReceiver = this.b0;
        if (view != null) {
            this.a0.m(view);
            imageReceiver.p0(this.Y);
        }
        imageReceiver.I();
        m0(false);
    }

    @Override // sn9
    public final void W() {
        this.b0.K();
        yq3.q(this.a.a).v(this);
    }

    @Override // sn9
    public final void X(Canvas canvas) {
        fc2 fc2Var;
        zb2 zb2Var;
        Drawable drawable;
        TLRPC.Document document = this.Z;
        if (document == null) {
            return;
        }
        if (this.q0 != j0()) {
            l0();
        }
        canvas.save();
        wo9 wo9Var = this.a;
        canvas.translate(-wo9Var.S, 0.0f);
        boolean z = this.m0;
        int i = this.i0;
        if (z && !this.b0.h(canvas, null)) {
            int v0 = xrb.v0(wo9Var.D() ? xrb.zc : xrb.xe, wo9Var.D);
            Paint paint = this.c0;
            paint.setColor(v0);
            canvas.drawRoundRect(i, hl.M(10.0f), hl.M(86.0f) + i, hl.M(96.0f), hl.M(6.0f), hl.M(6.0f), paint);
        }
        this.a0.draw(canvas);
        this.d0.setColor(xrb.v0(wo9Var.D() ? xrb.wc : xrb.ue, wo9Var.D));
        this.e0.setColor(xrb.v0(wo9Var.D() ? xrb.jc : xrb.ee, wo9Var.D));
        int M = z ? hl.M(97.0f) + i : this.h0 + this.j0 + this.k0;
        int M2 = hl.M(11.0f);
        int M3 = hl.M(2.0f) + this.f0.getHeight() + M2;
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
        if (document == null || (fc2Var = wo9Var.E) == null || (zb2Var = wo9Var.F) == null || !zb2Var.W1(fc2Var)) {
            rectF.setEmpty();
        } else {
            if (wo9Var.D()) {
                trb trbVar = wo9Var.D;
                drawable = trbVar != null ? trbVar.getDrawable("drawableMsgOutMenu") : null;
                if (drawable == null) {
                    drawable = xrb.P0("drawableMsgOutMenu");
                }
            } else {
                drawable = xrb.c4;
            }
            int M4 = (this.q0 + this.b.right) - hl.M(32.0f);
            int M5 = hl.M(7.0f);
            drawable.setBounds(M4, M5, drawable.getIntrinsicWidth() + M4, drawable.getIntrinsicHeight() + M5);
            drawable.draw(canvas);
            rectF.set(M4 - hl.M(8.0f), 0.0f, hl.M(8.0f) + drawable.getIntrinsicWidth() + M4, hl.M(54.0f));
        }
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0145  */
    @Override // sn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z(MotionEvent motionEvent) {
        boolean z;
        fc2 fc2Var;
        zb2 zb2Var;
        float x = motionEvent.getX();
        wo9 wo9Var = this.a;
        int i = wo9Var.S;
        int i2 = wo9Var.a;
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
                if (z3 && document != null && document != null && (fc2Var = wo9Var.E) != null && (zb2Var = wo9Var.F) != null && zb2Var.W1(fc2Var)) {
                    View view = this.Y;
                    if (view != null) {
                        view.playSoundEffect(0);
                    }
                    wo9Var.F.F(wo9Var.E, document, G());
                }
                return true;
            }
        }
        boolean z4 = this.m0;
        if (f >= (z4 ? this.i0 : this.h0) && f <= this.q0 - hl.M(12.0f) && y >= hl.M(10.0f)) {
            if (y <= hl.M(z4 ? 96.0f : 53.0f)) {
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
                            hl.t2(k0, zc4.C(document), document.mime_type, activity2, wo9Var.D, false);
                        }
                    } else {
                        RadialProgress2 radialProgress2 = this.a0;
                        if (b == 1 && document != null) {
                            zc4.H(i2).Y(document, wo9Var.b, 1, 1);
                            this.n0 = (byte) 2;
                            radialProgress2.setIcon(3, true, true);
                        } else if (b == 2 && document != null) {
                            zc4.H(i2).g(document);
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

    @Override // wq3
    public final int getObserverTag() {
        return this.r0;
    }

    @Override // wq3
    public final void h(long j, long j2) {
        this.a0.o(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
        if (this.n0 != 2) {
            m0(true);
        }
    }

    public final int j0() {
        wo9 wo9Var = this.a;
        int i = wo9Var.C;
        int i2 = this.c;
        if (i > 0) {
            Rect rect = this.b;
            i2 = Math.min(i2, Math.max(0, (i - rect.left) - rect.right));
        }
        return i2 + wo9Var.S + wo9Var.T;
    }

    public final File k0() {
        TLRPC.Document document = this.Z;
        if (document == null) {
            return null;
        }
        wo9 wo9Var = this.a;
        zc4.H(wo9Var.a);
        File K = zc4.K(document, null, false, true);
        if (K != null && K.exists()) {
            return K;
        }
        zc4.H(wo9Var.a);
        return zc4.K(document, null, true, true);
    }

    public final void l0() {
        int i;
        int i2;
        this.q0 = j0();
        if (this.m0) {
            i = hl.M(97.0f);
            i2 = this.i0;
        } else {
            i = this.h0 + this.j0;
            i2 = this.k0;
        }
        int d = b00.d(48.0f, this.q0 - (i + i2), hl.M(40.0f));
        wo9 wo9Var = this.a;
        float M = hl.M(wo9Var.M - 1);
        TextPaint textPaint = this.d0;
        jl9.o(textPaint, M);
        this.e0.setTextSize(hl.M(wo9Var.M - 3));
        TLRPC.Document document = this.Z;
        CharSequence ellipsize = TextUtils.ellipsize(document == null ? "" : zc4.C(document), textPaint, d, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.f0 = new StaticLayout(ellipsize, this.d0, d, alignment, 1.0f, 0.0f, false);
        this.g0 = new StaticLayout(document != null ? hl.j0(document.size, false, false) : "", this.e0, d, alignment, 1.0f, 0.0f, false);
    }

    public final void m0(boolean z) {
        wo9 wo9Var = this.a;
        boolean z2 = this.m0;
        RadialProgress2 radialProgress2 = this.a0;
        if (z2) {
            radialProgress2.g(xrb.cf, xrb.df, xrb.ef, xrb.ff);
            radialProgress2.d = xrb.v0(xrb.Yd, wo9Var.D);
        } else {
            radialProgress2.g(wo9Var.D() ? xrb.Ec : xrb.Ze, wo9Var.D() ? xrb.Fc : xrb.af, wo9Var.D() ? xrb.Gb : xrb.ld, wo9Var.D() ? xrb.Hb : xrb.md);
            radialProgress2.d = xrb.v0(wo9Var.D() ? xrb.uc : xrb.se, wo9Var.D);
        }
        String s = zc4.s(null, this.Z);
        File k0 = k0();
        if (k0 != null && k0.exists()) {
            yq3.q(wo9Var.a).v(this);
            this.n0 = (byte) 0;
            radialProgress2.setIcon(z2 ? 4 : 5, false, z);
        } else if (TextUtils.isEmpty(s)) {
            radialProgress2.setIcon(4, false, z);
        } else {
            yq3.q(wo9Var.a).a(s, null, this);
            if (zc4.H(wo9Var.a).T(s)) {
                this.n0 = (byte) 2;
                Float s2 = lp5.z().s(s);
                radialProgress2.o(z, s2 != null ? s2.floatValue() : 0.0f);
                radialProgress2.setIcon(3, true, z);
            } else {
                this.n0 = (byte) 1;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            }
        }
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // wq3
    public final void l(long j, long j2) {
    }
}
