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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class sp9 extends vo9 {
    public final yp9 Z;
    public final yp9[] a0;
    public int b0;
    public LinearGradient c0;
    public final Matrix d0;
    public final Paint e0;

    public sp9(zp9 zp9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(zp9Var, rect, i);
        this.d0 = new Matrix();
        this.e0 = new Paint(1);
        yp9 yp9Var = new yp9(zp9Var, spannableStringBuilder, this.c);
        this.Z = yp9Var;
        this.a0 = new yp9[]{yp9Var};
    }

    @Override // vo9
    public final int J() {
        Rect rect = this.b;
        return this.Z.b.getHeight() + rect.top + rect.bottom;
    }

    @Override // vo9
    public final int K() {
        Rect rect = this.b;
        return this.Z.q() + rect.left + rect.right;
    }

    @Override // vo9
    public final int L() {
        Rect rect = this.b;
        return this.Z.r() + rect.left + rect.right;
    }

    @Override // vo9
    public final orb[] M() {
        return this.a0;
    }

    @Override // vo9
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override // vo9
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override // vo9
    public final void X(Canvas canvas) {
        yp9 yp9Var = this.Z;
        int i = yp9Var.f;
        zp9 zp9Var = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, zp9Var.C, J(), nr7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            yp9Var.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        yp9Var.d(canvas, yp9Var.T);
        if (zp9Var.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            gm.drawAnimatedEmojis(canvas, yp9Var.b, yp9Var.F, 0.0f, yp9Var.x, 0.0f, 0.0f, 0.0f, 1.0f);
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
        canvas.drawRect(0.0f, 0.0f, zp9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // vo9
    public final void Y(Canvas canvas, int i, float f) {
        yp9 yp9Var = this.Z;
        int i2 = yp9Var.f;
        zp9 zp9Var = this.a;
        int i3 = zp9Var.C;
        TextPaint textPaint = zp9Var.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i3, J(), nr7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            yp9Var.c = (this.b.left + j0) - i2;
        }
        canvas.save();
        canvas.translate(j0 - i2, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        textPaint.linkColor = ctb.v0(zp9Var.D() ? ctb.Yc : ctb.Xc, zp9Var.D);
        gm7.b(canvas, yp9Var.b, i, f, new vc8((Object) this, (Object) this.Y, (byte) 24));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.d0;
        matrix.reset();
        matrix.postTranslate(((System.currentTimeMillis() % 2000) / 2000.0f) * this.c, 0.0f);
        this.c0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, zp9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // vo9
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        yp9 yp9Var = this.Z;
        if (j0 == 0) {
            return yp9Var.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = yp9Var.t(motionEvent);
        motionEvent.offsetLocation(j0, 0.0f);
        return t;
    }

    @Override // vo9, em7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // vo9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2, i3);
        int j0 = j0();
        if (j0 != 0) {
            yp9 yp9Var = this.Z;
            yp9Var.c = (i + j0) - yp9Var.f;
        }
    }

    public final int j0() {
        zp9 zp9Var = this.a;
        if (!zp9Var.H()) {
            return 0;
        }
        int M = (zp9Var.C + zp9Var.T) - gl.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.Z.r();
    }

    public final void k0() {
        zp9 zp9Var = this.a;
        int v0 = ctb.v0(zp9Var.D() ? ctb.Wc : ctb.Vc, zp9Var.D);
        if (this.c0 == null || this.b0 != v0) {
            this.b0 = v0;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{ctb.p1(0.7f, v0), ctb.p1(0.25f, v0), ctb.p1(0.7f, v0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
            this.c0 = linearGradient;
            Paint paint = this.e0;
            paint.setShader(linearGradient);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // vo9
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        vo9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override // vo9
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override // vo9
    public final boolean v(CharacterStyle characterStyle, int i, no9 no9Var) {
        if (!this.Z.o(characterStyle, no9Var)) {
            return false;
        }
        Rect rect = this.b;
        no9Var.e = (j0() + rect.left) - r0.f;
        no9Var.f = i + rect.top;
        return true;
    }
}
