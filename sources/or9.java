// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class or9 extends rq9 {
    public final ur9 Z;
    public final ur9[] a0;
    public int b0;
    public LinearGradient c0;
    public final Matrix d0;
    public final Paint e0;

    public or9(vr9 vr9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(vr9Var, rect, i);
        this.d0 = new Matrix();
        this.e0 = new Paint(1);
        ur9 ur9Var = new ur9(vr9Var, spannableStringBuilder, this.c);
        this.Z = ur9Var;
        this.a0 = new ur9[]{ur9Var};
    }

    @Override // rq9
    public final int J() {
        Rect rect = this.b;
        return this.Z.b.getHeight() + rect.top + rect.bottom;
    }

    @Override // rq9
    public final int K() {
        Rect rect = this.b;
        return this.Z.q() + rect.left + rect.right;
    }

    @Override // rq9
    public final int L() {
        Rect rect = this.b;
        return this.Z.r() + rect.left + rect.right;
    }

    @Override // rq9
    public final wtb[] M() {
        return this.a0;
    }

    @Override // rq9
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override // rq9
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override // rq9
    public final void X(Canvas canvas) {
        ur9 ur9Var = this.Z;
        int i = ur9Var.f;
        vr9 vr9Var = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, vr9Var.C, J(), rt7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            ur9Var.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        ur9Var.d(canvas, ur9Var.T);
        if (vr9Var.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            pm.drawAnimatedEmojis(canvas, ur9Var.b, ur9Var.F, 0.0f, ur9Var.x, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        if (j0 != 0) {
            canvas.restore();
        }
        k0();
        Matrix matrix = this.d0;
        matrix.reset();
        matrix.postTranslate(((System.currentTimeMillis() % 2000) / 2000.0f) * this.c, 0.0f);
        this.c0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, vr9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // rq9
    public final void Y(Canvas canvas, int i, float f) {
        ur9 ur9Var = this.Z;
        int i2 = ur9Var.f;
        vr9 vr9Var = this.a;
        int i3 = vr9Var.C;
        TextPaint textPaint = vr9Var.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i3, J(), rt7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            ur9Var.c = (this.b.left + j0) - i2;
        }
        canvas.save();
        canvas.translate(j0 - i2, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        textPaint.linkColor = lvb.v0(vr9Var.D() ? lvb.Yc : lvb.Xc, vr9Var.D);
        hn7.b(canvas, ur9Var.b, i, f, new ue8((Object) this, (Object) this.Y, (byte) 24));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.d0;
        matrix.reset();
        matrix.postTranslate(((System.currentTimeMillis() % 2000) / 2000.0f) * this.c, 0.0f);
        this.c0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, vr9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // rq9
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        ur9 ur9Var = this.Z;
        if (j0 == 0) {
            return ur9Var.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = ur9Var.t(motionEvent);
        motionEvent.offsetLocation(j0, 0.0f);
        return t;
    }

    @Override // rq9, fn7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // rq9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2, i3);
        int j0 = j0();
        if (j0 != 0) {
            ur9 ur9Var = this.Z;
            ur9Var.c = (i + j0) - ur9Var.f;
        }
    }

    public final int j0() {
        vr9 vr9Var = this.a;
        if (!vr9Var.H()) {
            return 0;
        }
        int M = (vr9Var.C + vr9Var.T) - pl.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.Z.r();
    }

    public final void k0() {
        vr9 vr9Var = this.a;
        int v0 = lvb.v0(vr9Var.D() ? lvb.Wc : lvb.Vc, vr9Var.D);
        if (this.c0 == null || this.b0 != v0) {
            this.b0 = v0;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{lvb.p1(0.7f, v0), lvb.p1(0.25f, v0), lvb.p1(0.7f, v0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
            this.c0 = linearGradient;
            Paint paint = this.e0;
            paint.setShader(linearGradient);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // rq9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        rq9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override // rq9
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override // rq9
    public final boolean v(CharacterStyle characterStyle, int i, jq9 jq9Var) {
        if (!this.Z.o(characterStyle, jq9Var)) {
            return false;
        }
        Rect rect = this.b;
        jq9Var.e = (j0() + rect.left) - r0.f;
        jq9Var.f = i + rect.top;
        return true;
    }
}
