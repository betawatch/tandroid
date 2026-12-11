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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ns9 extends qr9 {
    public final ts9 Z;
    public final ts9[] a0;
    public int b0;
    public LinearGradient c0;
    public final Matrix d0;
    public final Paint e0;

    public ns9(us9 us9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(us9Var, rect, i);
        this.d0 = new Matrix();
        this.e0 = new Paint(1);
        ts9 ts9Var = new ts9(us9Var, spannableStringBuilder, this.c);
        this.Z = ts9Var;
        this.a0 = new ts9[]{ts9Var};
    }

    @Override // qr9
    public final int J() {
        Rect rect = this.b;
        return this.Z.b.getHeight() + rect.top + rect.bottom;
    }

    @Override // qr9
    public final int K() {
        Rect rect = this.b;
        return this.Z.q() + rect.left + rect.right;
    }

    @Override // qr9
    public final int L() {
        Rect rect = this.b;
        return this.Z.r() + rect.left + rect.right;
    }

    @Override // qr9
    public final vub[] M() {
        return this.a0;
    }

    @Override // qr9
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override // qr9
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override // qr9
    public final void X(Canvas canvas) {
        ts9 ts9Var = this.Z;
        int i = ts9Var.f;
        us9 us9Var = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, us9Var.C, J(), ru7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            ts9Var.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        ts9Var.d(canvas, ts9Var.T);
        if (us9Var.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            an.drawAnimatedEmojis(canvas, ts9Var.b, ts9Var.F, 0.0f, ts9Var.x, 0.0f, 0.0f, 0.0f, 1.0f);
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
        canvas.drawRect(0.0f, 0.0f, us9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // qr9
    public final void Y(Canvas canvas, int i, float f) {
        ts9 ts9Var = this.Z;
        int i2 = ts9Var.f;
        us9 us9Var = this.a;
        int i3 = us9Var.C;
        TextPaint textPaint = us9Var.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i3, J(), ru7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            ts9Var.c = (this.b.left + j0) - i2;
        }
        canvas.save();
        canvas.translate(j0 - i2, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        textPaint.linkColor = jwb.w0(us9Var.D() ? jwb.Yc : jwb.Xc, us9Var.D);
        ho7.b(canvas, ts9Var.b, i, f, new ld8((Object) this, (Object) this.Y, (byte) 24));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.d0;
        matrix.reset();
        matrix.postTranslate(((System.currentTimeMillis() % 2000) / 2000.0f) * this.c, 0.0f);
        this.c0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, us9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // qr9
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        ts9 ts9Var = this.Z;
        if (j0 == 0) {
            return ts9Var.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = ts9Var.t(motionEvent);
        motionEvent.offsetLocation(j0, 0.0f);
        return t;
    }

    @Override // qr9, fo7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // qr9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2, i3);
        int j0 = j0();
        if (j0 != 0) {
            ts9 ts9Var = this.Z;
            ts9Var.c = (i + j0) - ts9Var.f;
        }
    }

    public final int j0() {
        us9 us9Var = this.a;
        if (!us9Var.H()) {
            return 0;
        }
        int M = (us9Var.C + us9Var.T) - am.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.Z.r();
    }

    public final void k0() {
        us9 us9Var = this.a;
        int w0 = jwb.w0(us9Var.D() ? jwb.Wc : jwb.Vc, us9Var.D);
        if (this.c0 == null || this.b0 != w0) {
            this.b0 = w0;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{jwb.r1(0.7f, w0), jwb.r1(0.25f, w0), jwb.r1(0.7f, w0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
            this.c0 = linearGradient;
            Paint paint = this.e0;
            paint.setShader(linearGradient);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // qr9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        qr9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override // qr9
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override // qr9
    public final boolean v(CharacterStyle characterStyle, int i, ir9 ir9Var) {
        if (!this.Z.o(characterStyle, ir9Var)) {
            return false;
        }
        Rect rect = this.b;
        ir9Var.e = (j0() + rect.left) - r0.f;
        ir9Var.f = i + rect.top;
        return true;
    }
}
