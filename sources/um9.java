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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class um9 extends lm9 implements tq3 {
    public final TLRPC.Document X;
    public final RadialProgress2 Y;
    public final ImageReceiver Z;
    public final Paint a0;
    public final TextPaint b0;
    public final TextPaint c0;
    public StaticLayout d0;
    public StaticLayout e0;
    public final int f0;
    public final int g0;
    public final int h0;
    public final int i0;
    public final RectF j0;
    public final boolean k0;
    public byte l0;
    public boolean m0;
    public boolean n0;
    public int o0;
    public final int p0;

    public um9(pn9 pn9Var, Rect rect, int i, TL_iv.pageBlockDocument pageblockdocument) {
        super(pn9Var, rect, i);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.Z = imageReceiver;
        this.a0 = new Paint(1);
        this.b0 = new TextPaint(1);
        this.c0 = new TextPaint(1);
        int M = gl.M(16.0f);
        this.f0 = M;
        int M2 = gl.M(9.0f);
        int M3 = gl.M(42.0f);
        this.h0 = M3;
        this.i0 = gl.M(14.0f);
        this.j0 = new RectF();
        this.o0 = -1;
        TLRPC.Document s = pn9Var.s(pageblockdocument.document_id);
        this.X = s;
        int M4 = gl.M(10.0f) + pn9Var.S;
        this.g0 = M4;
        boolean W2 = y57.W2(s);
        this.k0 = W2;
        this.p0 = vq3.q(pn9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.Y = radialProgress2;
        radialProgress2.setCircleRadius(M3 / 2);
        if (W2) {
            M = ((gl.M(86.0f) - M3) / 2) + M4;
            M2 = gl.M(10.0f) + ((gl.M(86.0f) - M3) / 2);
        }
        radialProgress2.p(M, M2, M + M3, M3 + M2);
        imageReceiver.q0(gl.M(6.0f));
        imageReceiver.A1 = true;
        if (W2) {
            TLRPC.PhotoSize x = tc4.x(s.thumbs, ep7.q5, false, null, true);
            imageReceiver.i0(M4, gl.M(10.0f), gl.M(86.0f), gl.M(86.0f));
            imageReceiver.d0(x != null ? io5.c(x, s) : null, "86_86", ho5.i(s.thumbs), null, pn9Var.b, 1);
        }
        j0();
        k0(false);
    }

    @Override // tq3
    public final void B(boolean z) {
        k0(true);
    }

    @Override // lm9
    public final int H() {
        Rect rect = this.b;
        return gl.M(this.k0 ? 106.0f : 60.0f) + rect.top + rect.bottom;
    }

    @Override // lm9
    public final int I() {
        int i;
        int i2;
        boolean z = this.k0;
        pn9 pn9Var = this.a;
        if (z) {
            i2 = gl.M(86.0f) + (this.g0 - pn9Var.S);
        } else {
            StaticLayout staticLayout = this.e0;
            if (staticLayout == null || staticLayout.getLineCount() <= 0) {
                i = 0;
            } else {
                StaticLayout staticLayout2 = this.e0;
                i = (int) Math.ceil(staticLayout2.getLineWidth(staticLayout2.getLineCount() - 1));
            }
            i2 = (this.f0 - pn9Var.S) + this.h0 + this.i0 + i;
        }
        Rect rect = this.b;
        return rect.left + i2 + rect.right;
    }

    @Override // lm9
    public final int J() {
        String C;
        String j0;
        TLRPC.Document document = this.X;
        if (document == null) {
            j0 = "";
            C = "";
        } else {
            C = tc4.C(document);
            j0 = gl.j0(document.size, false, false);
        }
        int min = Math.min(this.c, Math.max(gl.M(220.0f), gl.M(48.0f) + (this.k0 ? gl.M(107.0f) : this.f0 + this.h0 + this.i0) + ((int) Math.ceil(Math.max(this.b0.measureText(C), this.c0.measureText(j0))))));
        Rect rect = this.b;
        return rect.left + min + rect.right;
    }

    @Override // tq3
    public final void M(String str) {
        this.Y.o(true, 1.0f);
        k0(true);
    }

    @Override // lm9
    public final void S() {
        View view = this.W;
        ImageReceiver imageReceiver = this.Z;
        if (view != null) {
            this.Y.m(view);
            imageReceiver.p0(this.W);
        }
        imageReceiver.I();
        k0(false);
    }

    @Override // lm9
    public final void U() {
        this.Z.K();
        vq3.q(this.a.a).v(this);
    }

    @Override // lm9
    public final void V(Canvas canvas) {
        ec2 ec2Var;
        yb2 yb2Var;
        Drawable drawable;
        TLRPC.Document document = this.X;
        if (document == null) {
            return;
        }
        if (this.o0 != h0()) {
            j0();
        }
        canvas.save();
        pn9 pn9Var = this.a;
        canvas.translate(-pn9Var.S, 0.0f);
        boolean z = this.k0;
        int i = this.g0;
        if (z && !this.Z.h(canvas, null)) {
            int v0 = pqb.v0(pn9Var.D() ? pqb.zc : pqb.xe, pn9Var.D);
            Paint paint = this.a0;
            paint.setColor(v0);
            canvas.drawRoundRect(i, gl.M(10.0f), gl.M(86.0f) + i, gl.M(96.0f), gl.M(6.0f), gl.M(6.0f), paint);
        }
        this.Y.draw(canvas);
        this.b0.setColor(pqb.v0(pn9Var.D() ? pqb.wc : pqb.ue, pn9Var.D));
        this.c0.setColor(pqb.v0(pn9Var.D() ? pqb.jc : pqb.ee, pn9Var.D));
        int M = z ? gl.M(97.0f) + i : this.f0 + this.h0 + this.i0;
        int M2 = gl.M(11.0f);
        int M3 = gl.M(2.0f) + this.d0.getHeight() + M2;
        canvas.save();
        float f = M;
        canvas.translate(f, M2);
        this.d0.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(f, M3);
        this.e0.draw(canvas);
        canvas.restore();
        RectF rectF = this.j0;
        if (document == null || (ec2Var = pn9Var.E) == null || (yb2Var = pn9Var.F) == null || !yb2Var.W1(ec2Var)) {
            rectF.setEmpty();
        } else {
            if (pn9Var.D()) {
                kqb kqbVar = pn9Var.D;
                drawable = kqbVar != null ? kqbVar.getDrawable("drawableMsgOutMenu") : null;
                if (drawable == null) {
                    drawable = pqb.P0("drawableMsgOutMenu");
                }
            } else {
                drawable = pqb.c4;
            }
            int M4 = (this.o0 + this.b.right) - gl.M(32.0f);
            int M5 = gl.M(7.0f);
            drawable.setBounds(M4, M5, drawable.getIntrinsicWidth() + M4, drawable.getIntrinsicHeight() + M5);
            drawable.draw(canvas);
            rectF.set(M4 - gl.M(8.0f), 0.0f, gl.M(8.0f) + drawable.getIntrinsicWidth() + M4, gl.M(54.0f));
        }
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0145  */
    @Override // lm9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean X(MotionEvent motionEvent) {
        boolean z;
        ec2 ec2Var;
        yb2 yb2Var;
        float x = motionEvent.getX();
        pn9 pn9Var = this.a;
        int i = pn9Var.S;
        int i2 = pn9Var.a;
        float f = x + i;
        float y = motionEvent.getY();
        boolean contains = this.j0.contains(f, y);
        if (motionEvent.getActionMasked() == 0 && contains) {
            this.n0 = true;
            return true;
        }
        boolean z2 = this.n0;
        TLRPC.Document document = this.X;
        if (z2) {
            if (motionEvent.getActionMasked() == 2 && !contains) {
                this.n0 = false;
                return true;
            }
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                boolean z3 = motionEvent.getActionMasked() == 1 && contains;
                this.n0 = false;
                if (z3 && document != null && document != null && (ec2Var = pn9Var.E) != null && (yb2Var = pn9Var.F) != null && yb2Var.W1(ec2Var)) {
                    View view = this.W;
                    if (view != null) {
                        view.playSoundEffect(0);
                    }
                    pn9Var.F.F(pn9Var.E, document, E());
                }
                return true;
            }
        }
        boolean z4 = this.k0;
        if (f >= (z4 ? this.g0 : this.f0) && f <= this.o0 - gl.M(12.0f) && y >= gl.M(10.0f)) {
            if (y <= gl.M(z4 ? 96.0f : 53.0f)) {
                z = true;
                if (motionEvent.getActionMasked() != 0 && z) {
                    this.m0 = true;
                    return true;
                }
                if (motionEvent.getActionMasked() == 1 || !this.m0) {
                    if (motionEvent.getActionMasked() == 3) {
                        this.m0 = false;
                    }
                    return this.m0;
                }
                this.m0 = false;
                if (z) {
                    View view2 = this.W;
                    if (view2 != null) {
                        view2.playSoundEffect(0);
                    }
                    byte b = this.l0;
                    if (b == 0) {
                        View view3 = this.W;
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
                        File i0 = i0();
                        if (activity2 != null && i0 != null) {
                            gl.t2(i0, tc4.C(document), document.mime_type, activity2, pn9Var.D, false);
                        }
                    } else {
                        RadialProgress2 radialProgress2 = this.Y;
                        if (b == 1 && document != null) {
                            tc4.H(i2).Y(document, pn9Var.b, 1, 1);
                            this.l0 = (byte) 2;
                            radialProgress2.setIcon(3, true, true);
                        } else if (b == 2 && document != null) {
                            tc4.H(i2).g(document);
                            this.l0 = (byte) 1;
                            radialProgress2.setIcon(2, false, true);
                        }
                    }
                    View view4 = this.W;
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
        return this.m0;
    }

    @Override // tq3
    public final int getObserverTag() {
        return this.p0;
    }

    public final int h0() {
        pn9 pn9Var = this.a;
        int i = pn9Var.C;
        int i2 = this.c;
        if (i > 0) {
            Rect rect = this.b;
            i2 = Math.min(i2, Math.max(0, (i - rect.left) - rect.right));
        }
        return i2 + pn9Var.S + pn9Var.T;
    }

    @Override // tq3
    public final void i(long j, long j2) {
        this.Y.o(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
        if (this.l0 != 2) {
            k0(true);
        }
    }

    public final File i0() {
        TLRPC.Document document = this.X;
        if (document == null) {
            return null;
        }
        pn9 pn9Var = this.a;
        tc4.H(pn9Var.a);
        File K = tc4.K(document, null, false, true);
        if (K != null && K.exists()) {
            return K;
        }
        tc4.H(pn9Var.a);
        return tc4.K(document, null, true, true);
    }

    public final void j0() {
        int i;
        int i2;
        this.o0 = h0();
        if (this.k0) {
            i = gl.M(97.0f);
            i2 = this.g0;
        } else {
            i = this.f0 + this.h0;
            i2 = this.i0;
        }
        int d = b00.d(48.0f, this.o0 - (i + i2), gl.M(40.0f));
        pn9 pn9Var = this.a;
        float M = gl.M(pn9Var.M - 1);
        TextPaint textPaint = this.b0;
        ck9.p(textPaint, M);
        this.c0.setTextSize(gl.M(pn9Var.M - 3));
        TLRPC.Document document = this.X;
        CharSequence ellipsize = TextUtils.ellipsize(document == null ? "" : tc4.C(document), textPaint, d, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.d0 = new StaticLayout(ellipsize, this.b0, d, alignment, 1.0f, 0.0f, false);
        this.e0 = new StaticLayout(document != null ? gl.j0(document.size, false, false) : "", this.c0, d, alignment, 1.0f, 0.0f, false);
    }

    public final void k0(boolean z) {
        pn9 pn9Var = this.a;
        boolean z2 = this.k0;
        RadialProgress2 radialProgress2 = this.Y;
        if (z2) {
            radialProgress2.g(pqb.cf, pqb.df, pqb.ef, pqb.ff);
            radialProgress2.d = pqb.v0(pqb.Yd, pn9Var.D);
        } else {
            radialProgress2.g(pn9Var.D() ? pqb.Ec : pqb.Ze, pn9Var.D() ? pqb.Fc : pqb.af, pn9Var.D() ? pqb.Gb : pqb.ld, pn9Var.D() ? pqb.Hb : pqb.md);
            radialProgress2.d = pqb.v0(pn9Var.D() ? pqb.uc : pqb.se, pn9Var.D);
        }
        String s = tc4.s(null, this.X);
        File i0 = i0();
        if (i0 != null && i0.exists()) {
            vq3.q(pn9Var.a).v(this);
            this.l0 = (byte) 0;
            radialProgress2.setIcon(z2 ? 4 : 5, false, z);
        } else if (TextUtils.isEmpty(s)) {
            radialProgress2.setIcon(4, false, z);
        } else {
            vq3.q(pn9Var.a).a(s, null, this);
            if (tc4.H(pn9Var.a).T(s)) {
                this.l0 = (byte) 2;
                Float s2 = ho5.z().s(s);
                radialProgress2.o(z, s2 != null ? s2.floatValue() : 0.0f);
                radialProgress2.setIcon(3, true, z);
            } else {
                this.l0 = (byte) 1;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            }
        }
        View view = this.W;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // tq3
    public final void l(long j, long j2) {
    }
}
