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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sn9 extends vm9 {
    public final yn9 X;
    public final yn9[] Y;
    public int Z;
    public LinearGradient a0;
    public final Matrix b0;
    public final Paint c0;

    public sn9(zn9 zn9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(zn9Var, rect, i);
        this.b0 = new Matrix();
        this.c0 = new Paint(1);
        yn9 yn9Var = new yn9(zn9Var, spannableStringBuilder, this.c);
        this.X = yn9Var;
        this.Y = new yn9[]{yn9Var};
    }

    @Override // vm9
    public final int H() {
        Rect rect = this.b;
        return this.X.b.getHeight() + rect.top + rect.bottom;
    }

    @Override // vm9
    public final int I() {
        Rect rect = this.b;
        return this.X.q() + rect.left + rect.right;
    }

    @Override // vm9
    public final int J() {
        Rect rect = this.b;
        return this.X.r() + rect.left + rect.right;
    }

    @Override // vm9
    public final mpb[] K() {
        return this.Y;
    }

    @Override // vm9
    public final void S() {
        this.X.i(this.W);
    }

    @Override // vm9
    public final void U() {
        this.X.f(this.W);
    }

    @Override // vm9
    public final void V(Canvas canvas) {
        yn9 yn9Var = this.X;
        int i = yn9Var.f;
        zn9 zn9Var = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, zn9Var.C, H(), op7.d4, 31);
        int h0 = h0();
        if (h0 != 0) {
            yn9Var.c = (this.b.left + h0) - i;
            canvas.save();
            canvas.translate(h0, 0.0f);
        }
        yn9Var.d(canvas, yn9Var.T);
        if (zn9Var.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            hn.drawAnimatedEmojis(canvas, yn9Var.b, yn9Var.F, 0.0f, yn9Var.x, 0.0f, 0.0f, 0.0f, 1.0f);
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
        canvas.drawRect(0.0f, 0.0f, zn9Var.C, H(), this.c0);
        canvas.restore();
        View view = this.W;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // vm9
    public final void W(Canvas canvas, int i, float f) {
        yn9 yn9Var = this.X;
        int i2 = yn9Var.f;
        zn9 zn9Var = this.a;
        int i3 = zn9Var.C;
        TextPaint textPaint = zn9Var.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i3, H(), op7.d4, 31);
        int h0 = h0();
        if (h0 != 0) {
            yn9Var.c = (this.b.left + h0) - i2;
        }
        canvas.save();
        canvas.translate(h0 - i2, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        textPaint.linkColor = brb.v0(zn9Var.D() ? brb.Yc : brb.Xc, zn9Var.D);
        zk7.b(canvas, yn9Var.b, i, f, new va8((Object) this, (Object) this.W, (byte) 24));
        canvas.restore();
        textPaint.setColor(color);
        i0();
        Matrix matrix = this.b0;
        matrix.reset();
        matrix.postTranslate(((System.currentTimeMillis() % 2000) / 2000.0f) * this.c, 0.0f);
        this.a0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, zn9Var.C, H(), this.c0);
        canvas.restore();
        View view = this.W;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // vm9
    public final boolean X(MotionEvent motionEvent) {
        int h0 = h0();
        yn9 yn9Var = this.X;
        if (h0 == 0) {
            return yn9Var.t(motionEvent);
        }
        motionEvent.offsetLocation(-h0, 0.0f);
        boolean t = yn9Var.t(motionEvent);
        motionEvent.offsetLocation(h0, 0.0f);
        return t;
    }

    @Override // vm9
    public final void Y(int i, int i2, int i3) {
        super.Y(i, i2, i3);
        int h0 = h0();
        if (h0 != 0) {
            yn9 yn9Var = this.X;
            yn9Var.c = (i + h0) - yn9Var.f;
        }
    }

    @Override // vm9, xk7
    public final Layout a() {
        return this.X.b;
    }

    public final int h0() {
        zn9 zn9Var = this.a;
        if (!zn9Var.H()) {
            return 0;
        }
        int L = (zn9Var.C + zn9Var.T) - hm.L(14.0f);
        Rect rect = this.b;
        return ((L - rect.right) - rect.left) - this.X.r();
    }

    public final void i0() {
        zn9 zn9Var = this.a;
        int v0 = brb.v0(zn9Var.D() ? brb.Wc : brb.Vc, zn9Var.D);
        if (this.a0 == null || this.Z != v0) {
            this.Z = v0;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{brb.p1(0.7f, v0), brb.p1(0.25f, v0), brb.p1(0.7f, v0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
            this.a0 = linearGradient;
            Paint paint = this.c0;
            paint.setShader(linearGradient);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // vm9
    public final void j(SpannableStringBuilder spannableStringBuilder) {
        vm9.k(spannableStringBuilder, this.X, this.Y);
    }

    @Override // vm9
    public final boolean r(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override // vm9
    public final boolean t(CharacterStyle characterStyle, int i, nm9 nm9Var) {
        if (!this.X.o(characterStyle, nm9Var)) {
            return false;
        }
        Rect rect = this.b;
        nm9Var.e = (h0() + rect.left) - r0.f;
        nm9Var.f = i + rect.top;
        return true;
    }
}
