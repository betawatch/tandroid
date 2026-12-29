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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class qu9 extends tt9 {
    public final wu9 c0;
    public final wu9[] d0;
    public int e0;
    public LinearGradient f0;
    public final Matrix g0;
    public final Paint h0;

    public qu9(xu9 xu9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(xu9Var, rect, i);
        this.g0 = new Matrix();
        this.h0 = new Paint(1);
        wu9 wu9Var = new wu9(xu9Var, spannableStringBuilder, this.c);
        this.c0 = wu9Var;
        this.d0 = new wu9[]{wu9Var};
    }

    @Override // tt9
    public final int J() {
        Rect rect = this.b;
        return this.c0.b.getHeight() + rect.top + rect.bottom;
    }

    @Override // tt9
    public final int K() {
        Rect rect = this.b;
        return this.c0.q() + rect.left + rect.right;
    }

    @Override // tt9
    public final int L() {
        Rect rect = this.b;
        return this.c0.r() + rect.left + rect.right;
    }

    @Override // tt9
    public final ike[] M() {
        return this.d0;
    }

    @Override // tt9
    public final void U() {
        this.c0.k(this.b0);
    }

    @Override // tt9
    public final void W() {
        this.c0.h(this.b0);
    }

    @Override // tt9
    public final void X(Canvas canvas) {
        wu9 wu9Var = this.c0;
        int i = wu9Var.f;
        xu9 xu9Var = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, xu9Var.C, J(), ex7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            wu9Var.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        wu9Var.d(canvas, wu9Var.W);
        if (xu9Var.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            nn.drawAnimatedEmojis(canvas, wu9Var.b, wu9Var.I, 0.0f, wu9Var.x, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        if (j0 != 0) {
            canvas.restore();
        }
        k0();
        Matrix matrix = this.g0;
        matrix.reset();
        matrix.postTranslate(((System.currentTimeMillis() % 2000) / 2000.0f) * this.c, 0.0f);
        this.f0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, xu9Var.C, J(), this.h0);
        canvas.restore();
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // tt9
    public final void Y(Canvas canvas, int i, float f) {
        wu9 wu9Var = this.c0;
        int i2 = wu9Var.f;
        xu9 xu9Var = this.a;
        int i3 = xu9Var.C;
        TextPaint textPaint = xu9Var.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i3, J(), ex7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            wu9Var.c = (this.b.left + j0) - i2;
        }
        canvas.save();
        canvas.translate(j0 - i2, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        textPaint.linkColor = yle.u0(xu9Var.D() ? yle.Sc : yle.Rc, xu9Var.D);
        mq7.b(canvas, wu9Var.b, i, f, new ve8((Object) this, (Object) this.b0, (byte) 29));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.g0;
        matrix.reset();
        matrix.postTranslate(((System.currentTimeMillis() % 2000) / 2000.0f) * this.c, 0.0f);
        this.f0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, xu9Var.C, J(), this.h0);
        canvas.restore();
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // tt9
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        wu9 wu9Var = this.c0;
        if (j0 == 0) {
            return wu9Var.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = wu9Var.t(motionEvent);
        motionEvent.offsetLocation(j0, 0.0f);
        return t;
    }

    @Override // tt9, kq7
    public final Layout a() {
        return this.c0.b;
    }

    @Override // tt9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2, i3);
        int j0 = j0();
        if (j0 != 0) {
            wu9 wu9Var = this.c0;
            wu9Var.c = (i + j0) - wu9Var.f;
        }
    }

    public final int j0() {
        xu9 xu9Var = this.a;
        if (!xu9Var.H()) {
            return 0;
        }
        int M = (xu9Var.C + xu9Var.T) - nm.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.c0.r();
    }

    public final void k0() {
        xu9 xu9Var = this.a;
        int u0 = yle.u0(xu9Var.D() ? yle.Qc : yle.Pc, xu9Var.D);
        if (this.f0 == null || this.e0 != u0) {
            this.e0 = u0;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{yle.q1(0.7f, u0), yle.q1(0.25f, u0), yle.q1(0.7f, u0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
            this.f0 = linearGradient;
            Paint paint = this.h0;
            paint.setShader(linearGradient);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // tt9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        tt9.m(spannableStringBuilder, this.c0, this.d0);
    }

    @Override // tt9
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override // tt9
    public final boolean v(CharacterStyle characterStyle, int i, lt9 lt9Var) {
        if (!this.c0.o(characterStyle, lt9Var)) {
            return false;
        }
        Rect rect = this.b;
        lt9Var.e = (j0() + rect.left) - r0.f;
        lt9Var.f = i + rect.top;
        return true;
    }
}
