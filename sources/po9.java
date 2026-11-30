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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class po9 extends sn9 {
    public final vo9 Z;
    public final vo9[] a0;
    public int b0;
    public LinearGradient c0;
    public final Matrix d0;
    public final Paint e0;

    public po9(wo9 wo9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(wo9Var, rect, i);
        this.d0 = new Matrix();
        this.e0 = new Paint(1);
        vo9 vo9Var = new vo9(wo9Var, spannableStringBuilder, this.c);
        this.Z = vo9Var;
        this.a0 = new vo9[]{vo9Var};
    }

    @Override // sn9
    public final int J() {
        Rect rect = this.b;
        return this.Z.b.getHeight() + rect.top + rect.bottom;
    }

    @Override // sn9
    public final int K() {
        Rect rect = this.b;
        return this.Z.q() + rect.left + rect.right;
    }

    @Override // sn9
    public final int L() {
        Rect rect = this.b;
        return this.Z.r() + rect.left + rect.right;
    }

    @Override // sn9
    public final iqb[] N() {
        return this.a0;
    }

    @Override // sn9
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override // sn9
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override // sn9
    public final void X(Canvas canvas) {
        vo9 vo9Var = this.Z;
        int i = vo9Var.f;
        wo9 wo9Var = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, wo9Var.C, J(), lq7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            vo9Var.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        vo9Var.d(canvas, vo9Var.T);
        if (wo9Var.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            hm.drawAnimatedEmojis(canvas, vo9Var.b, vo9Var.F, 0.0f, vo9Var.x, 0.0f, 0.0f, 0.0f, 1.0f);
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
        canvas.drawRect(0.0f, 0.0f, wo9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // sn9
    public final void Y(Canvas canvas, int i, float f) {
        vo9 vo9Var = this.Z;
        int i2 = vo9Var.f;
        wo9 wo9Var = this.a;
        int i3 = wo9Var.C;
        TextPaint textPaint = wo9Var.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i3, J(), lq7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            vo9Var.c = (this.b.left + j0) - i2;
        }
        canvas.save();
        canvas.translate(j0 - i2, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        textPaint.linkColor = xrb.v0(wo9Var.D() ? xrb.Yc : xrb.Xc, wo9Var.D);
        gl7.b(canvas, vo9Var.b, i, f, new rb8((Object) this, (Object) this.Y, (byte) 24));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.d0;
        matrix.reset();
        matrix.postTranslate(((System.currentTimeMillis() % 2000) / 2000.0f) * this.c, 0.0f);
        this.c0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, wo9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // sn9
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        vo9 vo9Var = this.Z;
        if (j0 == 0) {
            return vo9Var.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = vo9Var.t(motionEvent);
        motionEvent.offsetLocation(j0, 0.0f);
        return t;
    }

    @Override // sn9, el7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // sn9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2, i3);
        int j0 = j0();
        if (j0 != 0) {
            vo9 vo9Var = this.Z;
            vo9Var.c = (i + j0) - vo9Var.f;
        }
    }

    public final int j0() {
        wo9 wo9Var = this.a;
        if (!wo9Var.H()) {
            return 0;
        }
        int M = (wo9Var.C + wo9Var.T) - hl.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.Z.r();
    }

    public final void k0() {
        wo9 wo9Var = this.a;
        int v0 = xrb.v0(wo9Var.D() ? xrb.Wc : xrb.Vc, wo9Var.D);
        if (this.c0 == null || this.b0 != v0) {
            this.b0 = v0;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{xrb.p1(0.7f, v0), xrb.p1(0.25f, v0), xrb.p1(0.7f, v0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
            this.c0 = linearGradient;
            Paint paint = this.e0;
            paint.setShader(linearGradient);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // sn9
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        sn9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override // sn9
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override // sn9
    public final boolean v(CharacterStyle characterStyle, int i, kn9 kn9Var) {
        if (!this.Z.o(characterStyle, kn9Var)) {
            return false;
        }
        Rect rect = this.b;
        kn9Var.e = (j0() + rect.left) - r0.f;
        kn9Var.f = i + rect.top;
        return true;
    }
}
