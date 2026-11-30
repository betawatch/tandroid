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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class in9 extends lm9 {
    public final on9 X;
    public final on9[] Y;
    public int Z;
    public LinearGradient a0;
    public final Matrix b0;
    public final Paint c0;

    public in9(pn9 pn9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(pn9Var, rect, i);
        this.b0 = new Matrix();
        this.c0 = new Paint(1);
        on9 on9Var = new on9(pn9Var, spannableStringBuilder, this.c);
        this.X = on9Var;
        this.Y = new on9[]{on9Var};
    }

    @Override // lm9
    public final int H() {
        Rect rect = this.b;
        return this.X.b.getHeight() + rect.top + rect.bottom;
    }

    @Override // lm9
    public final int I() {
        Rect rect = this.b;
        return this.X.q() + rect.left + rect.right;
    }

    @Override // lm9
    public final int J() {
        Rect rect = this.b;
        return this.X.r() + rect.left + rect.right;
    }

    @Override // lm9
    public final apb[] K() {
        return this.Y;
    }

    @Override // lm9
    public final void S() {
        this.X.i(this.W);
    }

    @Override // lm9
    public final void U() {
        this.X.f(this.W);
    }

    @Override // lm9
    public final void V(Canvas canvas) {
        on9 on9Var = this.X;
        int i = on9Var.f;
        pn9 pn9Var = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, pn9Var.C, H(), ep7.d4, 31);
        int h0 = h0();
        if (h0 != 0) {
            on9Var.c = (this.b.left + h0) - i;
            canvas.save();
            canvas.translate(h0, 0.0f);
        }
        on9Var.d(canvas, on9Var.T);
        if (pn9Var.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            gm.drawAnimatedEmojis(canvas, on9Var.b, on9Var.F, 0.0f, on9Var.x, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        if (h0 != 0) {
            canvas.restore();
        }
        i0();
        Matrix matrix = this.b0;
        matrix.reset();
        matrix.postTranslate(((System.currentTimeMillis() % 2000) / 2000.0f) * this.c, 0.0f);
        this.a0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, pn9Var.C, H(), this.c0);
        canvas.restore();
        View view = this.W;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // lm9
    public final void W(Canvas canvas, int i, float f) {
        on9 on9Var = this.X;
        int i2 = on9Var.f;
        pn9 pn9Var = this.a;
        int i3 = pn9Var.C;
        TextPaint textPaint = pn9Var.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i3, H(), ep7.d4, 31);
        int h0 = h0();
        if (h0 != 0) {
            on9Var.c = (this.b.left + h0) - i2;
        }
        canvas.save();
        canvas.translate(h0 - i2, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        textPaint.linkColor = pqb.v0(pn9Var.D() ? pqb.Yc : pqb.Xc, pn9Var.D);
        ek7.b(canvas, on9Var.b, i, f, new ka8((Object) this, (Object) this.W, (byte) 24));
        canvas.restore();
        textPaint.setColor(color);
        i0();
        Matrix matrix = this.b0;
        matrix.reset();
        matrix.postTranslate(((System.currentTimeMillis() % 2000) / 2000.0f) * this.c, 0.0f);
        this.a0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, pn9Var.C, H(), this.c0);
        canvas.restore();
        View view = this.W;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // lm9
    public final boolean X(MotionEvent motionEvent) {
        int h0 = h0();
        on9 on9Var = this.X;
        if (h0 == 0) {
            return on9Var.t(motionEvent);
        }
        motionEvent.offsetLocation(-h0, 0.0f);
        boolean t = on9Var.t(motionEvent);
        motionEvent.offsetLocation(h0, 0.0f);
        return t;
    }

    @Override // lm9
    public final void Y(int i, int i2, int i3) {
        super.Y(i, i2, i3);
        int h0 = h0();
        if (h0 != 0) {
            on9 on9Var = this.X;
            on9Var.c = (i + h0) - on9Var.f;
        }
    }

    @Override // lm9, ck7
    public final Layout a() {
        return this.X.b;
    }

    public final int h0() {
        pn9 pn9Var = this.a;
        if (!pn9Var.H()) {
            return 0;
        }
        int M = (pn9Var.C + pn9Var.T) - gl.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.X.r();
    }

    public final void i0() {
        pn9 pn9Var = this.a;
        int v0 = pqb.v0(pn9Var.D() ? pqb.Wc : pqb.Vc, pn9Var.D);
        if (this.a0 == null || this.Z != v0) {
            this.Z = v0;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{pqb.p1(0.7f, v0), pqb.p1(0.25f, v0), pqb.p1(0.7f, v0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
            this.a0 = linearGradient;
            Paint paint = this.c0;
            paint.setShader(linearGradient);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // lm9
    public final void j(SpannableStringBuilder spannableStringBuilder) {
        lm9.k(spannableStringBuilder, this.X, this.Y);
    }

    @Override // lm9
    public final boolean r(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override // lm9
    public final boolean t(CharacterStyle characterStyle, int i, dm9 dm9Var) {
        if (!this.X.o(characterStyle, dm9Var)) {
            return false;
        }
        Rect rect = this.b;
        dm9Var.e = (h0() + rect.left) - r0.f;
        dm9Var.f = i + rect.top;
        return true;
    }
}
