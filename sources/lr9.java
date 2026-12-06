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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class lr9 extends cr9 implements qs3 {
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

    public lr9(gs9 gs9Var, Rect rect, int i, TL_iv.pageBlockDocument pageblockdocument) {
        super(gs9Var, rect, i);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b0 = imageReceiver;
        this.c0 = new Paint(1);
        this.d0 = new TextPaint(1);
        this.e0 = new TextPaint(1);
        int M = ul.M(16.0f);
        this.h0 = M;
        int M2 = ul.M(9.0f);
        int M3 = ul.M(42.0f);
        this.j0 = M3;
        this.k0 = ul.M(14.0f);
        this.l0 = new RectF();
        this.q0 = -1;
        TLRPC.Document s = gs9Var.s(pageblockdocument.document_id);
        this.Z = s;
        int M4 = ul.M(10.0f) + gs9Var.S;
        this.i0 = M4;
        boolean X2 = k97.X2(s);
        this.m0 = X2;
        this.r0 = ss3.q(gs9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.a0 = radialProgress2;
        radialProgress2.setCircleRadius(M3 / 2);
        if (X2) {
            M = ((ul.M(86.0f) - M3) / 2) + M4;
            M2 = ul.M(10.0f) + ((ul.M(86.0f) - M3) / 2);
        }
        radialProgress2.p(M, M2, M + M3, M3 + M2);
        imageReceiver.q0(ul.M(6.0f));
        imageReceiver.A1 = true;
        if (X2) {
            TLRPC.PhotoSize x = df4.x(s.thumbs, yt7.q5, false, null, true);
            imageReceiver.i0(M4, ul.M(10.0f), ul.M(86.0f), ul.M(86.0f));
            imageReceiver.d0(x != null ? sr5.c(x, s) : null, "86_86", rr5.i(s.thumbs), null, gs9Var.b, 1);
        }
        l0();
        m0(false);
    }

    @Override // qs3
    public final void C(boolean z) {
        m0(true);
    }

    @Override // cr9
    public final int J() {
        Rect rect = this.b;
        return ul.M(this.m0 ? 106.0f : 60.0f) + rect.top + rect.bottom;
    }

    @Override // cr9
    public final int K() {
        int i;
        int i2;
        boolean z = this.m0;
        gs9 gs9Var = this.a;
        if (z) {
            i2 = ul.M(86.0f) + (this.i0 - gs9Var.S);
        } else {
            StaticLayout staticLayout = this.g0;
            if (staticLayout == null || staticLayout.getLineCount() <= 0) {
                i = 0;
            } else {
                StaticLayout staticLayout2 = this.g0;
                i = (int) Math.ceil(staticLayout2.getLineWidth(staticLayout2.getLineCount() - 1));
            }
            i2 = (this.h0 - gs9Var.S) + this.j0 + this.k0 + i;
        }
        Rect rect = this.b;
        return rect.left + i2 + rect.right;
    }

    @Override // cr9
    public final int L() {
        String C;
        String j0;
        TLRPC.Document document = this.Z;
        if (document == null) {
            j0 = "";
            C = "";
        } else {
            C = df4.C(document);
            j0 = ul.j0(document.size, false, false);
        }
        int min = Math.min(this.c, Math.max(ul.M(220.0f), ul.M(48.0f) + (this.m0 ? ul.M(107.0f) : this.h0 + this.j0 + this.k0) + ((int) Math.ceil(Math.max(this.d0.measureText(C), this.e0.measureText(j0))))));
        Rect rect = this.b;
        return rect.left + min + rect.right;
    }

    @Override // qs3
    public final void O(String str) {
        this.a0.o(true, 1.0f);
        m0(true);
    }

    @Override // cr9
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

    @Override // cr9
    public final void W() {
        this.b0.K();
        ss3.q(this.a.a).v(this);
    }

    @Override // cr9
    public final void X(Canvas canvas) {
        qd2 qd2Var;
        kd2 kd2Var;
        Drawable drawable;
        TLRPC.Document document = this.Z;
        if (document == null) {
            return;
        }
        if (this.q0 != j0()) {
            l0();
        }
        canvas.save();
        gs9 gs9Var = this.a;
        canvas.translate(-gs9Var.S, 0.0f);
        boolean z = this.m0;
        int i = this.i0;
        if (z && !this.b0.h(canvas, null)) {
            int w0 = svb.w0(gs9Var.D() ? svb.zc : svb.xe, gs9Var.D);
            Paint paint = this.c0;
            paint.setColor(w0);
            canvas.drawRoundRect(i, ul.M(10.0f), ul.M(86.0f) + i, ul.M(96.0f), ul.M(6.0f), ul.M(6.0f), paint);
        }
        this.a0.draw(canvas);
        this.d0.setColor(svb.w0(gs9Var.D() ? svb.wc : svb.ue, gs9Var.D));
        this.e0.setColor(svb.w0(gs9Var.D() ? svb.jc : svb.ee, gs9Var.D));
        int M = z ? ul.M(97.0f) + i : this.h0 + this.j0 + this.k0;
        int M2 = ul.M(11.0f);
        int M3 = ul.M(2.0f) + this.f0.getHeight() + M2;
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
        if (document == null || (qd2Var = gs9Var.E) == null || (kd2Var = gs9Var.F) == null || !kd2Var.V1(qd2Var)) {
            rectF.setEmpty();
        } else {
            if (gs9Var.D()) {
                nvb nvbVar = gs9Var.D;
                drawable = nvbVar != null ? nvbVar.getDrawable("drawableMsgOutMenu") : null;
                if (drawable == null) {
                    drawable = svb.Q0("drawableMsgOutMenu");
                }
            } else {
                drawable = svb.c4;
            }
            int M4 = (this.q0 + this.b.right) - ul.M(32.0f);
            int M5 = ul.M(7.0f);
            drawable.setBounds(M4, M5, drawable.getIntrinsicWidth() + M4, drawable.getIntrinsicHeight() + M5);
            drawable.draw(canvas);
            rectF.set(M4 - ul.M(8.0f), 0.0f, ul.M(8.0f) + drawable.getIntrinsicWidth() + M4, ul.M(54.0f));
        }
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0145  */
    @Override // cr9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z(MotionEvent motionEvent) {
        boolean z;
        qd2 qd2Var;
        kd2 kd2Var;
        float x = motionEvent.getX();
        gs9 gs9Var = this.a;
        int i = gs9Var.S;
        int i2 = gs9Var.a;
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
                if (z3 && document != null && document != null && (qd2Var = gs9Var.E) != null && (kd2Var = gs9Var.F) != null && kd2Var.V1(qd2Var)) {
                    View view = this.Y;
                    if (view != null) {
                        view.playSoundEffect(0);
                    }
                    gs9Var.F.F(gs9Var.E, document, G());
                }
                return true;
            }
        }
        boolean z4 = this.m0;
        if (f >= (z4 ? this.i0 : this.h0) && f <= this.q0 - ul.M(12.0f) && y >= ul.M(10.0f)) {
            if (y <= ul.M(z4 ? 96.0f : 53.0f)) {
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
                            ul.u2(k0, df4.C(document), document.mime_type, activity2, gs9Var.D, false);
                        }
                    } else {
                        RadialProgress2 radialProgress2 = this.a0;
                        if (b == 1 && document != null) {
                            df4.H(i2).Z(document, gs9Var.b, 1, 1);
                            this.n0 = (byte) 2;
                            radialProgress2.setIcon(3, true, true);
                        } else if (b == 2 && document != null) {
                            df4.H(i2).g(document);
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

    @Override // qs3
    public final int getObserverTag() {
        return this.r0;
    }

    @Override // qs3
    public final void h(long j, long j2) {
        this.a0.o(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
        if (this.n0 != 2) {
            m0(true);
        }
    }

    public final int j0() {
        gs9 gs9Var = this.a;
        int i = gs9Var.C;
        int i2 = this.c;
        if (i > 0) {
            Rect rect = this.b;
            i2 = Math.min(i2, Math.max(0, (i - rect.left) - rect.right));
        }
        return i2 + gs9Var.S + gs9Var.T;
    }

    public final File k0() {
        TLRPC.Document document = this.Z;
        if (document == null) {
            return null;
        }
        gs9 gs9Var = this.a;
        df4.H(gs9Var.a);
        File L = df4.L(document, null, false, true);
        if (L != null && L.exists()) {
            return L;
        }
        df4.H(gs9Var.a);
        return df4.L(document, null, true, true);
    }

    public final void l0() {
        int i;
        int i2;
        this.q0 = j0();
        if (this.m0) {
            i = ul.M(97.0f);
            i2 = this.i0;
        } else {
            i = this.h0 + this.j0;
            i2 = this.k0;
        }
        int d = f10.d(48.0f, this.q0 - (i + i2), ul.M(40.0f));
        gs9 gs9Var = this.a;
        float M = ul.M(gs9Var.M - 1);
        TextPaint textPaint = this.d0;
        to9.p(textPaint, M);
        this.e0.setTextSize(ul.M(gs9Var.M - 3));
        TLRPC.Document document = this.Z;
        CharSequence ellipsize = TextUtils.ellipsize(document == null ? "" : df4.C(document), textPaint, d, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.f0 = new StaticLayout(ellipsize, this.d0, d, alignment, 1.0f, 0.0f, false);
        this.g0 = new StaticLayout(document != null ? ul.j0(document.size, false, false) : "", this.e0, d, alignment, 1.0f, 0.0f, false);
    }

    public final void m0(boolean z) {
        gs9 gs9Var = this.a;
        boolean z2 = this.m0;
        RadialProgress2 radialProgress2 = this.a0;
        if (z2) {
            radialProgress2.g(svb.cf, svb.df, svb.ef, svb.ff);
            radialProgress2.d = svb.w0(svb.Yd, gs9Var.D);
        } else {
            radialProgress2.g(gs9Var.D() ? svb.Ec : svb.Ze, gs9Var.D() ? svb.Fc : svb.af, gs9Var.D() ? svb.Gb : svb.ld, gs9Var.D() ? svb.Hb : svb.md);
            radialProgress2.d = svb.w0(gs9Var.D() ? svb.uc : svb.se, gs9Var.D);
        }
        String s = df4.s(null, this.Z);
        File k0 = k0();
        if (k0 != null && k0.exists()) {
            ss3.q(gs9Var.a).v(this);
            this.n0 = (byte) 0;
            radialProgress2.setIcon(z2 ? 4 : 5, false, z);
        } else if (TextUtils.isEmpty(s)) {
            radialProgress2.setIcon(4, false, z);
        } else {
            ss3.q(gs9Var.a).a(s, null, this);
            if (df4.H(gs9Var.a).U(s)) {
                this.n0 = (byte) 2;
                Float s2 = rr5.z().s(s);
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

    @Override // qs3
    public final void m(long j, long j2) {
    }
}
