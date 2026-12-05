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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class ar9 extends rq9 implements ms3 {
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

    public ar9(vr9 vr9Var, Rect rect, int i, TL_iv.pageBlockDocument pageblockdocument) {
        super(vr9Var, rect, i);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b0 = imageReceiver;
        this.c0 = new Paint(1);
        this.d0 = new TextPaint(1);
        this.e0 = new TextPaint(1);
        int M = pl.M(16.0f);
        this.h0 = M;
        int M2 = pl.M(9.0f);
        int M3 = pl.M(42.0f);
        this.j0 = M3;
        this.k0 = pl.M(14.0f);
        this.l0 = new RectF();
        this.q0 = -1;
        TLRPC.Document s = vr9Var.s(pageblockdocument.document_id);
        this.Z = s;
        int M4 = pl.M(10.0f) + vr9Var.S;
        this.i0 = M4;
        boolean X2 = e97.X2(s);
        this.m0 = X2;
        this.r0 = os3.q(vr9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.a0 = radialProgress2;
        radialProgress2.setCircleRadius(M3 / 2);
        if (X2) {
            M = ((pl.M(86.0f) - M3) / 2) + M4;
            M2 = pl.M(10.0f) + ((pl.M(86.0f) - M3) / 2);
        }
        radialProgress2.p(M, M2, M + M3, M3 + M2);
        imageReceiver.q0(pl.M(6.0f));
        imageReceiver.A1 = true;
        if (X2) {
            TLRPC.PhotoSize x = ze4.x(s.thumbs, rt7.q5, false, null, true);
            imageReceiver.i0(M4, pl.M(10.0f), pl.M(86.0f), pl.M(86.0f));
            imageReceiver.d0(x != null ? lr5.c(x, s) : null, "86_86", kr5.i(s.thumbs), null, vr9Var.b, 1);
        }
        l0();
        m0(false);
    }

    @Override // ms3
    public final void C(boolean z) {
        m0(true);
    }

    @Override // rq9
    public final int J() {
        Rect rect = this.b;
        return pl.M(this.m0 ? 106.0f : 60.0f) + rect.top + rect.bottom;
    }

    @Override // rq9
    public final int K() {
        int i;
        int i2;
        boolean z = this.m0;
        vr9 vr9Var = this.a;
        if (z) {
            i2 = pl.M(86.0f) + (this.i0 - vr9Var.S);
        } else {
            StaticLayout staticLayout = this.g0;
            if (staticLayout == null || staticLayout.getLineCount() <= 0) {
                i = 0;
            } else {
                StaticLayout staticLayout2 = this.g0;
                i = (int) Math.ceil(staticLayout2.getLineWidth(staticLayout2.getLineCount() - 1));
            }
            i2 = (this.h0 - vr9Var.S) + this.j0 + this.k0 + i;
        }
        Rect rect = this.b;
        return rect.left + i2 + rect.right;
    }

    @Override // rq9
    public final int L() {
        String C;
        String j0;
        TLRPC.Document document = this.Z;
        if (document == null) {
            j0 = "";
            C = "";
        } else {
            C = ze4.C(document);
            j0 = pl.j0(document.size, false, false);
        }
        int min = Math.min(this.c, Math.max(pl.M(220.0f), pl.M(48.0f) + (this.m0 ? pl.M(107.0f) : this.h0 + this.j0 + this.k0) + ((int) Math.ceil(Math.max(this.d0.measureText(C), this.e0.measureText(j0))))));
        Rect rect = this.b;
        return rect.left + min + rect.right;
    }

    @Override // ms3
    public final void O(String str) {
        this.a0.o(true, 1.0f);
        m0(true);
    }

    @Override // rq9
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

    @Override // rq9
    public final void W() {
        this.b0.K();
        os3.q(this.a.a).v(this);
    }

    @Override // rq9
    public final void X(Canvas canvas) {
        ld2 ld2Var;
        fd2 fd2Var;
        Drawable drawable;
        TLRPC.Document document = this.Z;
        if (document == null) {
            return;
        }
        if (this.q0 != j0()) {
            l0();
        }
        canvas.save();
        vr9 vr9Var = this.a;
        canvas.translate(-vr9Var.S, 0.0f);
        boolean z = this.m0;
        int i = this.i0;
        if (z && !this.b0.h(canvas, null)) {
            int v0 = lvb.v0(vr9Var.D() ? lvb.zc : lvb.xe, vr9Var.D);
            Paint paint = this.c0;
            paint.setColor(v0);
            canvas.drawRoundRect(i, pl.M(10.0f), pl.M(86.0f) + i, pl.M(96.0f), pl.M(6.0f), pl.M(6.0f), paint);
        }
        this.a0.draw(canvas);
        this.d0.setColor(lvb.v0(vr9Var.D() ? lvb.wc : lvb.ue, vr9Var.D));
        this.e0.setColor(lvb.v0(vr9Var.D() ? lvb.jc : lvb.ee, vr9Var.D));
        int M = z ? pl.M(97.0f) + i : this.h0 + this.j0 + this.k0;
        int M2 = pl.M(11.0f);
        int M3 = pl.M(2.0f) + this.f0.getHeight() + M2;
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
        if (document == null || (ld2Var = vr9Var.E) == null || (fd2Var = vr9Var.F) == null || !fd2Var.X1(ld2Var)) {
            rectF.setEmpty();
        } else {
            if (vr9Var.D()) {
                hvb hvbVar = vr9Var.D;
                drawable = hvbVar != null ? hvbVar.getDrawable("drawableMsgOutMenu") : null;
                if (drawable == null) {
                    drawable = lvb.P0("drawableMsgOutMenu");
                }
            } else {
                drawable = lvb.c4;
            }
            int M4 = (this.q0 + this.b.right) - pl.M(32.0f);
            int M5 = pl.M(7.0f);
            drawable.setBounds(M4, M5, drawable.getIntrinsicWidth() + M4, drawable.getIntrinsicHeight() + M5);
            drawable.draw(canvas);
            rectF.set(M4 - pl.M(8.0f), 0.0f, pl.M(8.0f) + drawable.getIntrinsicWidth() + M4, pl.M(54.0f));
        }
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0145  */
    @Override // rq9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z(MotionEvent motionEvent) {
        boolean z;
        ld2 ld2Var;
        fd2 fd2Var;
        float x = motionEvent.getX();
        vr9 vr9Var = this.a;
        int i = vr9Var.S;
        int i2 = vr9Var.a;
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
                if (z3 && document != null && document != null && (ld2Var = vr9Var.E) != null && (fd2Var = vr9Var.F) != null && fd2Var.X1(ld2Var)) {
                    View view = this.Y;
                    if (view != null) {
                        view.playSoundEffect(0);
                    }
                    vr9Var.F.F(vr9Var.E, document, G());
                }
                return true;
            }
        }
        boolean z4 = this.m0;
        if (f >= (z4 ? this.i0 : this.h0) && f <= this.q0 - pl.M(12.0f) && y >= pl.M(10.0f)) {
            if (y <= pl.M(z4 ? 96.0f : 53.0f)) {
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
                            pl.u2(k0, ze4.C(document), document.mime_type, activity2, vr9Var.D, false);
                        }
                    } else {
                        RadialProgress2 radialProgress2 = this.a0;
                        if (b == 1 && document != null) {
                            ze4.H(i2).Z(document, vr9Var.b, 1, 1);
                            this.n0 = (byte) 2;
                            radialProgress2.setIcon(3, true, true);
                        } else if (b == 2 && document != null) {
                            ze4.H(i2).g(document);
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

    @Override // ms3
    public final int getObserverTag() {
        return this.r0;
    }

    @Override // ms3
    public final void i(long j, long j2) {
        this.a0.o(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
        if (this.n0 != 2) {
            m0(true);
        }
    }

    public final int j0() {
        vr9 vr9Var = this.a;
        int i = vr9Var.C;
        int i2 = this.c;
        if (i > 0) {
            Rect rect = this.b;
            i2 = Math.min(i2, Math.max(0, (i - rect.left) - rect.right));
        }
        return i2 + vr9Var.S + vr9Var.T;
    }

    public final File k0() {
        TLRPC.Document document = this.Z;
        if (document == null) {
            return null;
        }
        vr9 vr9Var = this.a;
        ze4.H(vr9Var.a);
        File L = ze4.L(document, null, false, true);
        if (L != null && L.exists()) {
            return L;
        }
        ze4.H(vr9Var.a);
        return ze4.L(document, null, true, true);
    }

    public final void l0() {
        int i;
        int i2;
        this.q0 = j0();
        if (this.m0) {
            i = pl.M(97.0f);
            i2 = this.i0;
        } else {
            i = this.h0 + this.j0;
            i2 = this.k0;
        }
        int d = a10.d(48.0f, this.q0 - (i + i2), pl.M(40.0f));
        vr9 vr9Var = this.a;
        float M = pl.M(vr9Var.M - 1);
        TextPaint textPaint = this.d0;
        io9.o(textPaint, M);
        this.e0.setTextSize(pl.M(vr9Var.M - 3));
        TLRPC.Document document = this.Z;
        CharSequence ellipsize = TextUtils.ellipsize(document == null ? "" : ze4.C(document), textPaint, d, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.f0 = new StaticLayout(ellipsize, this.d0, d, alignment, 1.0f, 0.0f, false);
        this.g0 = new StaticLayout(document != null ? pl.j0(document.size, false, false) : "", this.e0, d, alignment, 1.0f, 0.0f, false);
    }

    public final void m0(boolean z) {
        vr9 vr9Var = this.a;
        boolean z2 = this.m0;
        RadialProgress2 radialProgress2 = this.a0;
        if (z2) {
            radialProgress2.g(lvb.cf, lvb.df, lvb.ef, lvb.ff);
            radialProgress2.d = lvb.v0(lvb.Yd, vr9Var.D);
        } else {
            radialProgress2.g(vr9Var.D() ? lvb.Ec : lvb.Ze, vr9Var.D() ? lvb.Fc : lvb.af, vr9Var.D() ? lvb.Gb : lvb.ld, vr9Var.D() ? lvb.Hb : lvb.md);
            radialProgress2.d = lvb.v0(vr9Var.D() ? lvb.uc : lvb.se, vr9Var.D);
        }
        String s = ze4.s(null, this.Z);
        File k0 = k0();
        if (k0 != null && k0.exists()) {
            os3.q(vr9Var.a).v(this);
            this.n0 = (byte) 0;
            radialProgress2.setIcon(z2 ? 4 : 5, false, z);
        } else if (TextUtils.isEmpty(s)) {
            radialProgress2.setIcon(4, false, z);
        } else {
            os3.q(vr9Var.a).a(s, null, this);
            if (ze4.H(vr9Var.a).U(s)) {
                this.n0 = (byte) 2;
                Float s2 = kr5.z().s(s);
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

    @Override // ms3
    public final void m(long j, long j2) {
    }
}
