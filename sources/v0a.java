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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class v0a extends yz9 {
    public final c1a c0;
    public final c1a[] d0;
    public int e0;
    public LinearGradient f0;
    public final Matrix g0;
    public final Paint h0;

    public v0a(d1a d1aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(d1aVar, rect, i);
        this.g0 = new Matrix();
        this.h0 = new Paint(1);
        c1a c1aVar = new c1a(d1aVar, spannableStringBuilder, this.c);
        this.c0 = c1aVar;
        this.d0 = new c1a[]{c1aVar};
    }

    @Override // yz9
    public final int J() {
        Rect rect = this.b;
        return this.c0.b.getHeight() + rect.top + rect.bottom;
    }

    @Override // yz9
    public final int K() {
        Rect rect = this.b;
        return this.c0.q() + rect.left + rect.right;
    }

    @Override // yz9
    public final int L() {
        Rect rect = this.b;
        return this.c0.r() + rect.left + rect.right;
    }

    @Override // yz9
    public final u4c[] M() {
        return this.d0;
    }

    @Override // yz9
    public final void U() {
        this.c0.k(this.b0);
    }

    @Override // yz9
    public final void W() {
        this.c0.h(this.b0);
    }

    @Override // yz9
    public final void X(Canvas canvas) {
        c1a c1aVar = this.c0;
        int i = c1aVar.f;
        d1a d1aVar = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, d1aVar.C, J(), v18.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            c1aVar.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        c1aVar.d(canvas, c1aVar.W);
        if (d1aVar.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            cn.drawAnimatedEmojis(canvas, c1aVar.b, c1aVar.I, 0.0f, c1aVar.x, 0.0f, 0.0f, 0.0f, 1.0f);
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
        canvas.drawRect(0.0f, 0.0f, d1aVar.C, J(), this.h0);
        canvas.restore();
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // yz9
    public final void Y(Canvas canvas, int i, float f) {
        c1a c1aVar = this.c0;
        int i2 = c1aVar.f;
        d1a d1aVar = this.a;
        int i3 = d1aVar.C;
        TextPaint textPaint = d1aVar.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i3, J(), v18.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            c1aVar.c = (this.b.left + j0) - i2;
        }
        canvas.save();
        canvas.translate(j0 - i2, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        textPaint.linkColor = j6c.u0(d1aVar.D() ? j6c.Sc : j6c.Rc, d1aVar.D);
        ev7.b(canvas, c1aVar.b, i, f, new kk8((Object) this, (Object) this.b0, (byte) 26));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.g0;
        matrix.reset();
        matrix.postTranslate(((System.currentTimeMillis() % 2000) / 2000.0f) * this.c, 0.0f);
        this.f0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, d1aVar.C, J(), this.h0);
        canvas.restore();
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // yz9
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        c1a c1aVar = this.c0;
        if (j0 == 0) {
            return c1aVar.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = c1aVar.t(motionEvent);
        motionEvent.offsetLocation(j0, 0.0f);
        return t;
    }

    @Override // yz9, cv7
    public final Layout a() {
        return this.c0.b;
    }

    @Override // yz9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2, i3);
        int j0 = j0();
        if (j0 != 0) {
            c1a c1aVar = this.c0;
            c1aVar.c = (i + j0) - c1aVar.f;
        }
    }

    public final int j0() {
        d1a d1aVar = this.a;
        if (!d1aVar.H()) {
            return 0;
        }
        int M = (d1aVar.C + d1aVar.T) - cm.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.c0.r();
    }

    public final void k0() {
        d1a d1aVar = this.a;
        int u0 = j6c.u0(d1aVar.D() ? j6c.Qc : j6c.Pc, d1aVar.D);
        if (this.f0 == null || this.e0 != u0) {
            this.e0 = u0;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{j6c.p1(0.7f, u0), j6c.p1(0.25f, u0), j6c.p1(0.7f, u0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
            this.f0 = linearGradient;
            Paint paint = this.h0;
            paint.setShader(linearGradient);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // yz9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        yz9.m(spannableStringBuilder, this.c0, this.d0);
    }

    @Override // yz9
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override // yz9
    public final boolean v(CharacterStyle characterStyle, int i, qz9 qz9Var) {
        if (!this.c0.o(characterStyle, qz9Var)) {
            return false;
        }
        Rect rect = this.b;
        qz9Var.e = (j0() + rect.left) - r0.f;
        qz9Var.f = i + rect.top;
        return true;
    }
}
