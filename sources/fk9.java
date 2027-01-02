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
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fk9 extends wj9 implements ar3 {
    public final dsb c0;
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

    public fk9(al9 al9Var, Rect rect, int i, gjc gjcVar) {
        super(al9Var, rect, i);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.e0 = imageReceiver;
        this.f0 = new Paint(1);
        this.g0 = new TextPaint(1);
        this.h0 = new TextPaint(1);
        int M = pm.M(16.0f);
        this.k0 = M;
        int M2 = pm.M(9.0f);
        int M3 = pm.M(42.0f);
        this.m0 = M3;
        this.n0 = pm.M(14.0f);
        this.o0 = new RectF();
        this.t0 = -1;
        dsb s = al9Var.s(gjcVar.document_id);
        this.c0 = s;
        int M4 = pm.M(10.0f) + al9Var.S;
        this.l0 = M4;
        boolean k3 = n57.k3(s);
        this.p0 = k3;
        this.u0 = cr3.q(al9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.d0 = radialProgress2;
        radialProgress2.setCircleRadius(M3 / 2);
        if (k3) {
            M = ((pm.M(86.0f) - M3) / 2) + M4;
            M2 = pm.M(10.0f) + ((pm.M(86.0f) - M3) / 2);
        }
        radialProgress2.o(M, M2, M + M3, M3 + M2);
        imageReceiver.o0(pm.M(6.0f));
        imageReceiver.C1 = true;
        if (k3) {
            qnc y = sc4.y(s.thumbs, jq7.q5, false, null, true);
            imageReceiver.g0(M4, pm.M(10.0f), pm.M(86.0f), pm.M(86.0f));
            imageReceiver.b0(y != null ? vo5.c(y, s) : null, "86_86", uo5.i(s.thumbs), null, al9Var.b, 1);
        }
        l0();
        m0(false);
    }

    @Override // ar3
    public final void F(boolean z) {
        m0(true);
    }

    @Override // wj9
    public final int J() {
        Rect rect = this.b;
        return pm.M(this.p0 ? 106.0f : 60.0f) + rect.top + rect.bottom;
    }

    @Override // wj9
    public final int K() {
        int i;
        int i2;
        boolean z = this.p0;
        al9 al9Var = this.a;
        if (z) {
            i2 = pm.M(86.0f) + (this.l0 - al9Var.S);
        } else {
            StaticLayout staticLayout = this.j0;
            if (staticLayout == null || staticLayout.getLineCount() <= 0) {
                i = 0;
            } else {
                StaticLayout staticLayout2 = this.j0;
                i = (int) Math.ceil(staticLayout2.getLineWidth(staticLayout2.getLineCount() - 1));
            }
            i2 = (this.k0 - al9Var.S) + this.m0 + this.n0 + i;
        }
        Rect rect = this.b;
        return rect.left + i2 + rect.right;
    }

    @Override // wj9
    public final int L() {
        String D;
        String j0;
        dsb dsbVar = this.c0;
        if (dsbVar == null) {
            j0 = "";
            D = "";
        } else {
            D = sc4.D(dsbVar);
            j0 = pm.j0(dsbVar.size, false, false);
        }
        int min = Math.min(this.c, Math.max(pm.M(220.0f), pm.M(48.0f) + (this.p0 ? pm.M(107.0f) : this.k0 + this.m0 + this.n0) + ((int) Math.ceil(Math.max(this.g0.measureText(D), this.h0.measureText(j0))))));
        Rect rect = this.b;
        return rect.left + min + rect.right;
    }

    @Override // ar3
    public final void T(String str) {
        this.d0.n(true, 1.0f);
        m0(true);
    }

    @Override // wj9
    public final void U() {
        View view = this.b0;
        ImageReceiver imageReceiver = this.e0;
        if (view != null) {
            this.d0.l(view);
            imageReceiver.n0(this.b0);
        }
        imageReceiver.H();
        m0(false);
    }

    @Override // wj9
    public final void W() {
        this.e0.J();
        cr3.q(this.a.a).v(this);
    }

    @Override // wj9
    public final void X(Canvas canvas) {
        Canvas canvas2;
        nb2 nb2Var;
        gb2 gb2Var;
        Drawable drawable;
        dsb dsbVar = this.c0;
        if (dsbVar == null) {
            return;
        }
        if (this.t0 != j0()) {
            l0();
        }
        canvas.save();
        al9 al9Var = this.a;
        canvas.translate(-al9Var.S, 0.0f);
        boolean z = this.p0;
        int i = this.l0;
        if (!z || this.e0.g(canvas)) {
            canvas2 = canvas;
        } else {
            int u0 = eve.u0(al9Var.D() ? eve.tc : eve.re, al9Var.D);
            Paint paint = this.f0;
            paint.setColor(u0);
            canvas2 = canvas;
            canvas2.drawRoundRect(i, pm.M(10.0f), pm.M(86.0f) + i, pm.M(96.0f), pm.M(6.0f), pm.M(6.0f), paint);
        }
        this.d0.draw(canvas2);
        this.g0.setColor(eve.u0(al9Var.D() ? eve.qc : eve.oe, al9Var.D));
        this.h0.setColor(eve.u0(al9Var.D() ? eve.dc : eve.Yd, al9Var.D));
        int M = z ? pm.M(97.0f) + i : this.k0 + this.m0 + this.n0;
        int M2 = pm.M(11.0f);
        int M3 = pm.M(2.0f) + this.i0.getHeight() + M2;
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
        if (dsbVar == null || (nb2Var = al9Var.E) == null || (gb2Var = al9Var.F) == null || !gb2Var.K2(nb2Var)) {
            rectF.setEmpty();
        } else {
            if (al9Var.D()) {
                ave aveVar = al9Var.D;
                drawable = aveVar != null ? aveVar.getDrawable("drawableMsgOutMenu") : null;
                if (drawable == null) {
                    drawable = eve.R0("drawableMsgOutMenu");
                }
            } else {
                drawable = eve.W3;
            }
            int M4 = (this.t0 + this.b.right) - pm.M(32.0f);
            int M5 = pm.M(7.0f);
            drawable.setBounds(M4, M5, drawable.getIntrinsicWidth() + M4, drawable.getIntrinsicHeight() + M5);
            drawable.draw(canvas2);
            rectF.set(M4 - pm.M(8.0f), 0.0f, pm.M(8.0f) + drawable.getIntrinsicWidth() + M4, pm.M(54.0f));
        }
        canvas2.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0145  */
    @Override // wj9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z(MotionEvent motionEvent) {
        boolean z;
        nb2 nb2Var;
        gb2 gb2Var;
        float x = motionEvent.getX();
        al9 al9Var = this.a;
        int i = al9Var.S;
        int i2 = al9Var.a;
        float f = x + i;
        float y = motionEvent.getY();
        boolean contains = this.o0.contains(f, y);
        if (motionEvent.getActionMasked() == 0 && contains) {
            this.s0 = true;
            return true;
        }
        boolean z2 = this.s0;
        dsb dsbVar = this.c0;
        if (z2) {
            if (motionEvent.getActionMasked() == 2 && !contains) {
                this.s0 = false;
                return true;
            }
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                boolean z3 = motionEvent.getActionMasked() == 1 && contains;
                this.s0 = false;
                if (z3 && dsbVar != null && dsbVar != null && (nb2Var = al9Var.E) != null && (gb2Var = al9Var.F) != null && gb2Var.K2(nb2Var)) {
                    View view = this.b0;
                    if (view != null) {
                        view.playSoundEffect(0);
                    }
                    al9Var.F.I(al9Var.E, dsbVar, G());
                }
                return true;
            }
        }
        boolean z4 = this.p0;
        if (f >= (z4 ? this.l0 : this.k0) && f <= this.t0 - pm.M(12.0f) && y >= pm.M(10.0f)) {
            if (y <= pm.M(z4 ? 96.0f : 53.0f)) {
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
                            pm.w2(k0, sc4.D(dsbVar), dsbVar.mime_type, activity2, al9Var.D, false);
                        }
                    } else {
                        RadialProgress2 radialProgress2 = this.d0;
                        if (b == 1 && dsbVar != null) {
                            sc4.I(i2).a0(dsbVar, al9Var.b, 1, 1);
                            this.q0 = (byte) 2;
                            radialProgress2.setIcon(3, true, true);
                        } else if (b == 2 && dsbVar != null) {
                            sc4.I(i2).g(dsbVar);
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

    @Override // ar3
    public final void f(long j, long j2) {
        this.d0.n(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
        if (this.q0 != 2) {
            m0(true);
        }
    }

    @Override // ar3
    public final int getObserverTag() {
        return this.u0;
    }

    public final int j0() {
        al9 al9Var = this.a;
        int i = al9Var.C;
        int i2 = this.c;
        if (i > 0) {
            Rect rect = this.b;
            i2 = Math.min(i2, Math.max(0, (i - rect.left) - rect.right));
        }
        return i2 + al9Var.S + al9Var.T;
    }

    public final File k0() {
        dsb dsbVar = this.c0;
        if (dsbVar == null) {
            return null;
        }
        al9 al9Var = this.a;
        sc4.I(al9Var.a);
        File M = sc4.M(dsbVar, null, false, true);
        if (M != null && M.exists()) {
            return M;
        }
        sc4.I(al9Var.a);
        return sc4.M(dsbVar, null, true, true);
    }

    public final void l0() {
        int i;
        int i2;
        this.t0 = j0();
        if (this.p0) {
            i = pm.M(97.0f);
            i2 = this.l0;
        } else {
            i = this.k0 + this.m0;
            i2 = this.n0;
        }
        int d = b50.d(48.0f, this.t0 - (i + i2), pm.M(40.0f));
        al9 al9Var = this.a;
        float M = pm.M(al9Var.M - 1);
        TextPaint textPaint = this.g0;
        s98.n(textPaint, M);
        this.h0.setTextSize(pm.M(al9Var.M - 3));
        dsb dsbVar = this.c0;
        CharSequence ellipsize = TextUtils.ellipsize(dsbVar == null ? "" : sc4.D(dsbVar), textPaint, d, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.i0 = new StaticLayout(ellipsize, this.g0, d, alignment, 1.0f, 0.0f, false);
        this.j0 = new StaticLayout(dsbVar != null ? pm.j0(dsbVar.size, false, false) : "", this.h0, d, alignment, 1.0f, 0.0f, false);
    }

    public final void m0(boolean z) {
        al9 al9Var = this.a;
        boolean z2 = this.p0;
        RadialProgress2 radialProgress2 = this.d0;
        if (z2) {
            radialProgress2.f(eve.We, eve.Xe, eve.Ye, eve.Ze);
            radialProgress2.d = eve.u0(eve.Sd, al9Var.D);
        } else {
            radialProgress2.f(al9Var.D() ? eve.yc : eve.Te, al9Var.D() ? eve.zc : eve.Ue, al9Var.D() ? eve.Ab : eve.fd, al9Var.D() ? eve.Bb : eve.gd);
            radialProgress2.d = eve.u0(al9Var.D() ? eve.oc : eve.me, al9Var.D);
        }
        String t = sc4.t(null, this.c0);
        File k0 = k0();
        if (k0 != null && k0.exists()) {
            cr3.q(al9Var.a).v(this);
            this.q0 = (byte) 0;
            radialProgress2.setIcon(z2 ? 4 : 5, false, z);
        } else if (TextUtils.isEmpty(t)) {
            radialProgress2.setIcon(4, false, z);
        } else {
            cr3.q(al9Var.a).a(t, null, this);
            if (sc4.I(al9Var.a).V(t)) {
                this.q0 = (byte) 2;
                Float s = uo5.z().s(t);
                radialProgress2.n(z, s != null ? s.floatValue() : 0.0f);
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

    @Override // ar3
    public final void o(long j, long j2) {
    }
}
