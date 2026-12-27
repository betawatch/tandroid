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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class g1a extends j0a {
    public final m1a c0;
    public final m1a[] d0;
    public int e0;
    public LinearGradient f0;
    public final Matrix g0;
    public final Paint h0;

    public g1a(n1a n1aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(n1aVar, rect, i);
        this.g0 = new Matrix();
        this.h0 = new Paint(1);
        m1a m1aVar = new m1a(n1aVar, spannableStringBuilder, this.c);
        this.c0 = m1aVar;
        this.d0 = new m1a[]{m1aVar};
    }

    @Override // j0a
    public final int J() {
        Rect rect = this.b;
        return this.c0.b.getHeight() + rect.top + rect.bottom;
    }

    @Override // j0a
    public final int K() {
        Rect rect = this.b;
        return this.c0.q() + rect.left + rect.right;
    }

    @Override // j0a
    public final int L() {
        Rect rect = this.b;
        return this.c0.r() + rect.left + rect.right;
    }

    @Override // j0a
    public final rod[] M() {
        return this.d0;
    }

    @Override // j0a
    public final void U() {
        this.c0.k(this.b0);
    }

    @Override // j0a
    public final void W() {
        this.c0.h(this.b0);
    }

    @Override // j0a
    public final void X(Canvas canvas) {
        m1a m1aVar = this.c0;
        int i = m1aVar.f;
        n1a n1aVar = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, n1aVar.C, J(), q28.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            m1aVar.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        m1aVar.d(canvas, m1aVar.W);
        if (n1aVar.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            ao.drawAnimatedEmojis(canvas, m1aVar.b, m1aVar.I, 0.0f, m1aVar.x, 0.0f, 0.0f, 0.0f, 1.0f);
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
        canvas.drawRect(0.0f, 0.0f, n1aVar.C, J(), this.h0);
        canvas.restore();
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // j0a
    public final void Y(Canvas canvas, int i, float f) {
        m1a m1aVar = this.c0;
        int i2 = m1aVar.f;
        n1a n1aVar = this.a;
        int i3 = n1aVar.C;
        TextPaint textPaint = n1aVar.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i3, J(), q28.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            m1aVar.c = (this.b.left + j0) - i2;
        }
        canvas.save();
        canvas.translate(j0 - i2, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        textPaint.linkColor = fqd.u0(n1aVar.D() ? fqd.Sc : fqd.Rc, n1aVar.D);
        xv7.b(canvas, m1aVar.b, i, f, new hk8((Object) this, (Object) this.b0, (byte) 28));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.g0;
        matrix.reset();
        matrix.postTranslate(((System.currentTimeMillis() % 2000) / 2000.0f) * this.c, 0.0f);
        this.f0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, n1aVar.C, J(), this.h0);
        canvas.restore();
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // j0a
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        m1a m1aVar = this.c0;
        if (j0 == 0) {
            return m1aVar.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = m1aVar.t(motionEvent);
        motionEvent.offsetLocation(j0, 0.0f);
        return t;
    }

    @Override // j0a, vv7
    public final Layout a() {
        return this.c0.b;
    }

    @Override // j0a
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2, i3);
        int j0 = j0();
        if (j0 != 0) {
            m1a m1aVar = this.c0;
            m1aVar.c = (i + j0) - m1aVar.f;
        }
    }

    public final int j0() {
        n1a n1aVar = this.a;
        if (!n1aVar.H()) {
            return 0;
        }
        int M = (n1aVar.C + n1aVar.T) - an.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.c0.r();
    }

    public final void k0() {
        n1a n1aVar = this.a;
        int u0 = fqd.u0(n1aVar.D() ? fqd.Qc : fqd.Pc, n1aVar.D);
        if (this.f0 == null || this.e0 != u0) {
            this.e0 = u0;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{fqd.q1(0.7f, u0), fqd.q1(0.25f, u0), fqd.q1(0.7f, u0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
            this.f0 = linearGradient;
            Paint paint = this.h0;
            paint.setShader(linearGradient);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // j0a
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        j0a.m(spannableStringBuilder, this.c0, this.d0);
    }

    @Override // j0a
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override // j0a
    public final boolean v(CharacterStyle characterStyle, int i, b0a b0aVar) {
        if (!this.c0.o(characterStyle, b0aVar)) {
            return false;
        }
        Rect rect = this.b;
        b0aVar.e = (j0() + rect.left) - r0.f;
        b0aVar.f = i + rect.top;
        return true;
    }
}
