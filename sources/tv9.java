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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class tv9 extends wu9 {
    public final zv9 Z;
    public final zv9[] a0;
    public int b0;
    public LinearGradient c0;
    public final Matrix d0;
    public final Paint e0;

    public tv9(aw9 aw9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(aw9Var, rect, i);
        this.d0 = new Matrix();
        this.e0 = new Paint(1);
        zv9 zv9Var = new zv9(aw9Var, spannableStringBuilder, this.c);
        this.Z = zv9Var;
        this.a0 = new zv9[]{zv9Var};
    }

    @Override // wu9
    public final int J() {
        Rect rect = this.b;
        return this.Z.b.getHeight() + rect.top + rect.bottom;
    }

    @Override // wu9
    public final int K() {
        Rect rect = this.b;
        return this.Z.q() + rect.left + rect.right;
    }

    @Override // wu9
    public final int L() {
        Rect rect = this.b;
        return this.Z.r() + rect.left + rect.right;
    }

    @Override // wu9
    public final azb[] M() {
        return this.a0;
    }

    @Override // wu9
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override // wu9
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override // wu9
    public final void X(Canvas canvas) {
        zv9 zv9Var = this.Z;
        int i = zv9Var.f;
        aw9 aw9Var = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, aw9Var.C, J(), xw7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            zv9Var.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        zv9Var.d(canvas, zv9Var.T);
        if (aw9Var.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            bn.drawAnimatedEmojis(canvas, zv9Var.b, zv9Var.F, 0.0f, zv9Var.x, 0.0f, 0.0f, 0.0f, 1.0f);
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
        canvas.drawRect(0.0f, 0.0f, aw9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // wu9
    public final void Y(Canvas canvas, int i, float f) {
        zv9 zv9Var = this.Z;
        int i2 = zv9Var.f;
        aw9 aw9Var = this.a;
        int i3 = aw9Var.C;
        TextPaint textPaint = aw9Var.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i3, J(), xw7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            zv9Var.c = (this.b.left + j0) - i2;
        }
        canvas.save();
        canvas.translate(j0 - i2, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        textPaint.linkColor = p0c.u0(aw9Var.D() ? p0c.Sc : p0c.Rc, aw9Var.D);
        lq7.b(canvas, zv9Var.b, i, f, new if8((Object) this, (Object) this.Y, (byte) 26));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.d0;
        matrix.reset();
        matrix.postTranslate(((System.currentTimeMillis() % 2000) / 2000.0f) * this.c, 0.0f);
        this.c0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, aw9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // wu9
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        zv9 zv9Var = this.Z;
        if (j0 == 0) {
            return zv9Var.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = zv9Var.t(motionEvent);
        motionEvent.offsetLocation(j0, 0.0f);
        return t;
    }

    @Override // wu9, jq7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // wu9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2, i3);
        int j0 = j0();
        if (j0 != 0) {
            zv9 zv9Var = this.Z;
            zv9Var.c = (i + j0) - zv9Var.f;
        }
    }

    public final int j0() {
        aw9 aw9Var = this.a;
        if (!aw9Var.H()) {
            return 0;
        }
        int M = (aw9Var.C + aw9Var.T) - bm.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.Z.r();
    }

    public final void k0() {
        aw9 aw9Var = this.a;
        int u0 = p0c.u0(aw9Var.D() ? p0c.Qc : p0c.Pc, aw9Var.D);
        if (this.c0 == null || this.b0 != u0) {
            this.b0 = u0;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{p0c.p1(0.7f, u0), p0c.p1(0.25f, u0), p0c.p1(0.7f, u0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
            this.c0 = linearGradient;
            Paint paint = this.e0;
            paint.setShader(linearGradient);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // wu9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        wu9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override // wu9
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override // wu9
    public final boolean v(CharacterStyle characterStyle, int i, ou9 ou9Var) {
        if (!this.Z.o(characterStyle, ou9Var)) {
            return false;
        }
        Rect rect = this.b;
        ou9Var.e = (j0() + rect.left) - r0.f;
        ou9Var.f = i + rect.top;
        return true;
    }
}
