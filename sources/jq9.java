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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class jq9 extends mp9 {
    public final pq9 Z;
    public final pq9[] a0;
    public int b0;
    public LinearGradient c0;
    public final Matrix d0;
    public final Paint e0;

    public jq9(qq9 qq9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(qq9Var, rect, i);
        this.d0 = new Matrix();
        this.e0 = new Paint(1);
        pq9 pq9Var = new pq9(qq9Var, spannableStringBuilder, this.c);
        this.Z = pq9Var;
        this.a0 = new pq9[]{pq9Var};
    }

    @Override // mp9
    public final int J() {
        Rect rect = this.b;
        return this.Z.b.getHeight() + rect.top + rect.bottom;
    }

    @Override // mp9
    public final int K() {
        Rect rect = this.b;
        return this.Z.q() + rect.left + rect.right;
    }

    @Override // mp9
    public final int L() {
        Rect rect = this.b;
        return this.Z.r() + rect.left + rect.right;
    }

    @Override // mp9
    public final isb[] M() {
        return this.a0;
    }

    @Override // mp9
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override // mp9
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override // mp9
    public final void X(Canvas canvas) {
        pq9 pq9Var = this.Z;
        int i = pq9Var.f;
        qq9 qq9Var = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, qq9Var.C, J(), ds7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            pq9Var.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        pq9Var.d(canvas, pq9Var.T);
        if (qq9Var.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            om.drawAnimatedEmojis(canvas, pq9Var.b, pq9Var.F, 0.0f, pq9Var.x, 0.0f, 0.0f, 0.0f, 1.0f);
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
        canvas.drawRect(0.0f, 0.0f, qq9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // mp9
    public final void Y(Canvas canvas, int i, float f) {
        pq9 pq9Var = this.Z;
        int i2 = pq9Var.f;
        qq9 qq9Var = this.a;
        int i3 = qq9Var.C;
        TextPaint textPaint = qq9Var.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i3, J(), ds7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            pq9Var.c = (this.b.left + j0) - i2;
        }
        canvas.save();
        canvas.translate(j0 - i2, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        textPaint.linkColor = wtb.v0(qq9Var.D() ? wtb.Yc : wtb.Xc, qq9Var.D);
        vm7.b(canvas, pq9Var.b, i, f, new ld8((Object) this, (Object) this.Y, (byte) 24));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.d0;
        matrix.reset();
        matrix.postTranslate(((System.currentTimeMillis() % 2000) / 2000.0f) * this.c, 0.0f);
        this.c0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, qq9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // mp9
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        pq9 pq9Var = this.Z;
        if (j0 == 0) {
            return pq9Var.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = pq9Var.t(motionEvent);
        motionEvent.offsetLocation(j0, 0.0f);
        return t;
    }

    @Override // mp9, tm7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // mp9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2, i3);
        int j0 = j0();
        if (j0 != 0) {
            pq9 pq9Var = this.Z;
            pq9Var.c = (i + j0) - pq9Var.f;
        }
    }

    public final int j0() {
        qq9 qq9Var = this.a;
        if (!qq9Var.H()) {
            return 0;
        }
        int M = (qq9Var.C + qq9Var.T) - ol.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.Z.r();
    }

    public final void k0() {
        qq9 qq9Var = this.a;
        int v0 = wtb.v0(qq9Var.D() ? wtb.Wc : wtb.Vc, qq9Var.D);
        if (this.c0 == null || this.b0 != v0) {
            this.b0 = v0;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{wtb.p1(0.7f, v0), wtb.p1(0.25f, v0), wtb.p1(0.7f, v0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
            this.c0 = linearGradient;
            Paint paint = this.e0;
            paint.setShader(linearGradient);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // mp9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        mp9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override // mp9
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override // mp9
    public final boolean v(CharacterStyle characterStyle, int i, ep9 ep9Var) {
        if (!this.Z.o(characterStyle, ep9Var)) {
            return false;
        }
        Rect rect = this.b;
        ep9Var.e = (j0() + rect.left) - r0.f;
        ep9Var.f = i + rect.top;
        return true;
    }
}
