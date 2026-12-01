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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class up9 extends xo9 {
    public final aq9 Z;
    public final aq9[] a0;
    public int b0;
    public LinearGradient c0;
    public final Matrix d0;
    public final Paint e0;

    public up9(bq9 bq9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(bq9Var, rect, i);
        this.d0 = new Matrix();
        this.e0 = new Paint(1);
        aq9 aq9Var = new aq9(bq9Var, spannableStringBuilder, this.c);
        this.Z = aq9Var;
        this.a0 = new aq9[]{aq9Var};
    }

    @Override // xo9
    public final int J() {
        Rect rect = this.b;
        return this.Z.b.getHeight() + rect.top + rect.bottom;
    }

    @Override // xo9
    public final int K() {
        Rect rect = this.b;
        return this.Z.q() + rect.left + rect.right;
    }

    @Override // xo9
    public final int L() {
        Rect rect = this.b;
        return this.Z.r() + rect.left + rect.right;
    }

    @Override // xo9
    public final qrb[] M() {
        return this.a0;
    }

    @Override // xo9
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override // xo9
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override // xo9
    public final void X(Canvas canvas) {
        aq9 aq9Var = this.Z;
        int i = aq9Var.f;
        bq9 bq9Var = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, bq9Var.C, J(), or7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            aq9Var.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        aq9Var.d(canvas, aq9Var.T);
        if (bq9Var.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            gm.drawAnimatedEmojis(canvas, aq9Var.b, aq9Var.F, 0.0f, aq9Var.x, 0.0f, 0.0f, 0.0f, 1.0f);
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
        canvas.drawRect(0.0f, 0.0f, bq9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // xo9
    public final void Y(Canvas canvas, int i, float f) {
        aq9 aq9Var = this.Z;
        int i2 = aq9Var.f;
        bq9 bq9Var = this.a;
        int i3 = bq9Var.C;
        TextPaint textPaint = bq9Var.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i3, J(), or7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            aq9Var.c = (this.b.left + j0) - i2;
        }
        canvas.save();
        canvas.translate(j0 - i2, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        textPaint.linkColor = etb.v0(bq9Var.D() ? etb.Yc : etb.Xc, bq9Var.D);
        gm7.b(canvas, aq9Var.b, i, f, new wc8((Object) this, (Object) this.Y, (byte) 24));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.d0;
        matrix.reset();
        matrix.postTranslate(((System.currentTimeMillis() % 2000) / 2000.0f) * this.c, 0.0f);
        this.c0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, bq9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // xo9
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        aq9 aq9Var = this.Z;
        if (j0 == 0) {
            return aq9Var.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = aq9Var.t(motionEvent);
        motionEvent.offsetLocation(j0, 0.0f);
        return t;
    }

    @Override // xo9, em7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // xo9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2, i3);
        int j0 = j0();
        if (j0 != 0) {
            aq9 aq9Var = this.Z;
            aq9Var.c = (i + j0) - aq9Var.f;
        }
    }

    public final int j0() {
        bq9 bq9Var = this.a;
        if (!bq9Var.H()) {
            return 0;
        }
        int M = (bq9Var.C + bq9Var.T) - gl.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.Z.r();
    }

    public final void k0() {
        bq9 bq9Var = this.a;
        int v0 = etb.v0(bq9Var.D() ? etb.Wc : etb.Vc, bq9Var.D);
        if (this.c0 == null || this.b0 != v0) {
            this.b0 = v0;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{etb.p1(0.7f, v0), etb.p1(0.25f, v0), etb.p1(0.7f, v0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
            this.c0 = linearGradient;
            Paint paint = this.e0;
            paint.setShader(linearGradient);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // xo9
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        xo9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override // xo9
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override // xo9
    public final boolean v(CharacterStyle characterStyle, int i, po9 po9Var) {
        if (!this.Z.o(characterStyle, po9Var)) {
            return false;
        }
        Rect rect = this.b;
        po9Var.e = (j0() + rect.left) - r0.f;
        po9Var.f = i + rect.top;
        return true;
    }
}
