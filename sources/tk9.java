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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tk9 extends wj9 {
    public final zk9 c0;
    public final zk9[] d0;
    public int e0;
    public LinearGradient f0;
    public final Matrix g0;
    public final Paint h0;

    public tk9(al9 al9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(al9Var, rect, i);
        this.g0 = new Matrix();
        this.h0 = new Paint(1);
        zk9 zk9Var = new zk9(al9Var, spannableStringBuilder, this.c);
        this.c0 = zk9Var;
        this.d0 = new zk9[]{zk9Var};
    }

    @Override // wj9
    public final int J() {
        Rect rect = this.b;
        return this.c0.b.getHeight() + rect.top + rect.bottom;
    }

    @Override // wj9
    public final int K() {
        Rect rect = this.b;
        return this.c0.q() + rect.left + rect.right;
    }

    @Override // wj9
    public final int L() {
        Rect rect = this.b;
        return this.c0.r() + rect.left + rect.right;
    }

    @Override // wj9
    public final ote[] M() {
        return this.d0;
    }

    @Override // wj9
    public final void U() {
        this.c0.k(this.b0);
    }

    @Override // wj9
    public final void W() {
        this.c0.f(this.b0);
    }

    @Override // wj9
    public final void X(Canvas canvas) {
        zk9 zk9Var = this.c0;
        int i = zk9Var.f;
        al9 al9Var = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, al9Var.C, J(), jq7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            zk9Var.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        zk9Var.d(canvas, zk9Var.W);
        if (al9Var.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            pn.drawAnimatedEmojis(canvas, zk9Var.b, zk9Var.I, 0.0f, zk9Var.x, 0.0f, 0.0f, 0.0f, 1.0f);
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
        canvas.drawRect(0.0f, 0.0f, al9Var.C, J(), this.h0);
        canvas.restore();
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // wj9
    public final void Y(Canvas canvas, int i, float f) {
        zk9 zk9Var = this.c0;
        int i2 = zk9Var.f;
        al9 al9Var = this.a;
        int i3 = al9Var.C;
        TextPaint textPaint = al9Var.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i3, J(), jq7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            zk9Var.c = (this.b.left + j0) - i2;
        }
        canvas.save();
        canvas.translate(j0 - i2, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        textPaint.linkColor = eve.u0(al9Var.D() ? eve.Sc : eve.Rc, al9Var.D);
        rj7.b(canvas, zk9Var.b, i, f, new n78((Object) this, (Object) this.b0, (byte) 28));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.g0;
        matrix.reset();
        matrix.postTranslate(((System.currentTimeMillis() % 2000) / 2000.0f) * this.c, 0.0f);
        this.f0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, al9Var.C, J(), this.h0);
        canvas.restore();
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // wj9
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        zk9 zk9Var = this.c0;
        if (j0 == 0) {
            return zk9Var.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = zk9Var.t(motionEvent);
        motionEvent.offsetLocation(j0, 0.0f);
        return t;
    }

    @Override // wj9, pj7
    public final Layout a() {
        return this.c0.b;
    }

    @Override // wj9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2, i3);
        int j0 = j0();
        if (j0 != 0) {
            zk9 zk9Var = this.c0;
            zk9Var.c = (i + j0) - zk9Var.f;
        }
    }

    public final int j0() {
        al9 al9Var = this.a;
        if (!al9Var.H()) {
            return 0;
        }
        int M = (al9Var.C + al9Var.T) - pm.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.c0.r();
    }

    public final void k0() {
        al9 al9Var = this.a;
        int u0 = eve.u0(al9Var.D() ? eve.Qc : eve.Pc, al9Var.D);
        if (this.f0 == null || this.e0 != u0) {
            this.e0 = u0;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{eve.q1(0.7f, u0), eve.q1(0.25f, u0), eve.q1(0.7f, u0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
            this.f0 = linearGradient;
            Paint paint = this.h0;
            paint.setShader(linearGradient);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // wj9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        wj9.m(spannableStringBuilder, this.c0, this.d0);
    }

    @Override // wj9
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override // wj9
    public final boolean v(CharacterStyle characterStyle, int i, pj9 pj9Var) {
        if (!this.c0.o(characterStyle, pj9Var)) {
            return false;
        }
        Rect rect = this.b;
        pj9Var.e = (j0() + rect.left) - r0.f;
        pj9Var.f = i + rect.top;
        return true;
    }
}
