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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class us9 extends xr9 {
    public final at9 Z;
    public final at9[] a0;
    public int b0;
    public LinearGradient c0;
    public final Matrix d0;
    public final Paint e0;

    public us9(bt9 bt9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(bt9Var, rect, i);
        this.d0 = new Matrix();
        this.e0 = new Paint(1);
        at9 at9Var = new at9(bt9Var, spannableStringBuilder, this.c);
        this.Z = at9Var;
        this.a0 = new at9[]{at9Var};
    }

    @Override // xr9
    public final int J() {
        Rect rect = this.b;
        return this.Z.b.getHeight() + rect.top + rect.bottom;
    }

    @Override // xr9
    public final int K() {
        Rect rect = this.b;
        return this.Z.q() + rect.left + rect.right;
    }

    @Override // xr9
    public final int L() {
        Rect rect = this.b;
        return this.Z.r() + rect.left + rect.right;
    }

    @Override // xr9
    public final zub[] M() {
        return this.a0;
    }

    @Override // xr9
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override // xr9
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override // xr9
    public final void X(Canvas canvas) {
        at9 at9Var = this.Z;
        int i = at9Var.f;
        bt9 bt9Var = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, bt9Var.C, J(), dv7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            at9Var.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        at9Var.d(canvas, at9Var.T);
        if (bt9Var.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            bn.drawAnimatedEmojis(canvas, at9Var.b, at9Var.F, 0.0f, at9Var.x, 0.0f, 0.0f, 0.0f, 1.0f);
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
        canvas.drawRect(0.0f, 0.0f, bt9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // xr9
    public final void Y(Canvas canvas, int i, float f) {
        at9 at9Var = this.Z;
        int i2 = at9Var.f;
        bt9 bt9Var = this.a;
        int i3 = bt9Var.C;
        TextPaint textPaint = bt9Var.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i3, J(), dv7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            at9Var.c = (this.b.left + j0) - i2;
        }
        canvas.save();
        canvas.translate(j0 - i2, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        textPaint.linkColor = nwb.w0(bt9Var.D() ? nwb.Yc : nwb.Xc, bt9Var.D);
        uo7.b(canvas, at9Var.b, i, f, new gg8((Object) this, (Object) this.Y, (byte) 23));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.d0;
        matrix.reset();
        matrix.postTranslate(((System.currentTimeMillis() % 2000) / 2000.0f) * this.c, 0.0f);
        this.c0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, bt9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // xr9
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        at9 at9Var = this.Z;
        if (j0 == 0) {
            return at9Var.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = at9Var.t(motionEvent);
        motionEvent.offsetLocation(j0, 0.0f);
        return t;
    }

    @Override // xr9, so7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // xr9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2, i3);
        int j0 = j0();
        if (j0 != 0) {
            at9 at9Var = this.Z;
            at9Var.c = (i + j0) - at9Var.f;
        }
    }

    public final int j0() {
        bt9 bt9Var = this.a;
        if (!bt9Var.H()) {
            return 0;
        }
        int M = (bt9Var.C + bt9Var.T) - bm.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.Z.r();
    }

    public final void k0() {
        bt9 bt9Var = this.a;
        int w0 = nwb.w0(bt9Var.D() ? nwb.Wc : nwb.Vc, bt9Var.D);
        if (this.c0 == null || this.b0 != w0) {
            this.b0 = w0;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{nwb.r1(0.7f, w0), nwb.r1(0.25f, w0), nwb.r1(0.7f, w0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
            this.c0 = linearGradient;
            Paint paint = this.e0;
            paint.setShader(linearGradient);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // xr9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        xr9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override // xr9
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override // xr9
    public final boolean v(CharacterStyle characterStyle, int i, pr9 pr9Var) {
        if (!this.Z.o(characterStyle, pr9Var)) {
            return false;
        }
        Rect rect = this.b;
        pr9Var.e = (j0() + rect.left) - r0.f;
        pr9Var.f = i + rect.top;
        return true;
    }
}
