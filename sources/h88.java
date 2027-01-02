// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class h88 implements z27, n59 {
    public final /* synthetic */ f98 a;

    public /* synthetic */ h88(f98 f98Var) {
        this.a = f98Var;
    }

    @Override // z27
    public final void A(rsb rsbVar, String str, Object obj) {
        f98 f98Var = this.a;
        sk.X(f98Var.g2, f98Var.f1, 1, new mv0(this, rsbVar, str, obj, (byte) 14));
    }

    @Override // z27
    public final Paint.FontMetricsInt D() {
        return this.a.F1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override // n59
    public final void R(View view, a69 a69Var, boolean z, boolean z2) {
        uv7 uv7Var = new uv7(this, a69Var, view, (byte) 12);
        if (z) {
            uv7Var.run();
        } else {
            this.a.X(uv7Var);
        }
    }

    @Override // z27
    public final void V(ghb ghbVar, boolean z, int i) {
        f98 f98Var = this.a;
        sk.X(f98Var.g2, f98Var.f1, 1, new x22(this, ghbVar, z, i, (byte) 1));
    }

    @Override // z27
    public final void Z(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.F1.F1(i, i2, charSequence, z);
    }

    @Override // n59
    public final boolean a0() {
        return true;
    }

    @Override // n59
    public final boolean b0() {
        ((n9b) this.a.u1).b(false);
        return false;
    }

    @Override // z27
    public final void c0(String str) {
        d88 d88Var = this.a.F1;
        d88Var.b0();
        d88Var.Y0.d(str);
    }

    @Override // n59
    public final boolean e1() {
        return false;
    }

    @Override // n59
    public final void D0() {
    }

    @Override // n59
    public final void z0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
