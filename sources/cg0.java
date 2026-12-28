// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class cg0 extends View {
    public qfe H;
    private Path I;
    public ColorMatrixColorFilter J;
    public ImageReceiver a;
    public ImageReceiver b;
    public int c;
    public int d;
    public cn e;
    public ColorFilter f;
    public sd0 h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public ValueAnimator y;

    public cg0(Context context) {
        super(context);
        this.c = -1;
        this.d = -1;
        this.x = true;
        ImageReceiver d = d();
        this.a = d;
        d.q1 = 0.0f;
        d.C1 = true;
        d.k1 = new ag0(this, (byte) 0);
    }

    public final void b() {
        Bitmap m;
        if (!this.r || this.b.m() != null || this.a.m() == null || (m = this.a.m()) == null || m.isRecycled()) {
            return;
        }
        this.b.d0(Utilities.E(m, false));
        invalidate();
    }

    public final void c() {
        this.a.f();
    }

    public ImageReceiver d() {
        return new ImageReceiver(this);
    }

    public final void e(Canvas canvas) {
        float measuredWidth;
        float measuredHeight;
        int i;
        if (this.H == null) {
            return;
        }
        Path path = this.I;
        if (path == null) {
            this.I = new Path();
        } else {
            path.rewind();
        }
        int i2 = this.c;
        if (i2 == -1 || (i = this.d) == -1) {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        } else {
            measuredWidth = i2;
            measuredHeight = i;
        }
        float M = this.H.c + nm.M(18.0f);
        float M2 = nm.M(28.0f);
        float f = (measuredWidth - M) / 2.0f;
        float f2 = measuredHeight / 2.0f;
        RectF rectF = nm.P;
        float f3 = M2 / 2.0f;
        rectF.set(f, f2 - f3, M + f, f2 + f3);
        this.I.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.I);
        ImageReceiver imageReceiver = this.b;
        if (imageReceiver != null && this.s) {
            imageReceiver.r1 = this.J;
            float alpha = imageReceiver.getAlpha();
            this.b.setAlpha(1.0f);
            this.b.g(canvas);
            this.b.setAlpha(alpha);
            this.b.r1 = null;
        }
        this.H.c(f + nm.M(9.0f), f2, 1.0f, -1, canvas);
        canvas.restore();
    }

    public final void f() {
        if (this.r) {
            if (this.b.m() != null && !this.b.m().isRecycled()) {
                this.b.m().recycle();
            }
            this.b.d0(null);
            b();
        }
    }

    public final void g(TLObject tLObject, sd0 sd0Var) {
        this.a.S(tLObject, sd0Var, null);
        f();
    }

    public cn getAnimatedEmojiDrawable() {
        return this.e;
    }

    public sd0 getAvatarDrawable() {
        sd0 sd0Var = this.h;
        if (sd0Var != null) {
            return sd0Var;
        }
        sd0 sd0Var2 = new sd0((wie) null);
        this.h = sd0Var2;
        return sd0Var2;
    }

    public ImageReceiver getImageReceiver() {
        return this.a;
    }

    public int[] getRoundRadius() {
        return this.a.a1;
    }

    public final void h(int i, long j, yt5 yt5Var, yt5 yt5Var2, Object obj, String str, String str2, String str3) {
        this.a.X(yt5Var, str, yt5Var2, str2, null, j, str3, obj, i);
        f();
    }

    public final void i(yt5 yt5Var, String str, yt5 yt5Var2, String str2, int i, Object obj) {
        l(yt5Var, str, yt5Var2, str2, null, null, i, obj);
    }

    public final void k(yt5 yt5Var, String str, yt5 yt5Var2, String str2, Drawable drawable, Object obj) {
        this.a.W(yt5Var, str, yt5Var2, str2, null, null, drawable, 0L, null, obj, 1);
        f();
    }

    public final void l(yt5 yt5Var, String str, yt5 yt5Var2, String str2, Drawable drawable, String str3, int i, Object obj) {
        this.a.X(yt5Var, str, yt5Var2, str2, drawable, i, str3, obj, 0);
        f();
    }

    public final void m(yt5 yt5Var, String str, Drawable drawable, Object obj) {
        l(yt5Var, str, null, null, drawable, null, 0, obj);
    }

    public final void o(yt5 yt5Var, String str, String str2, Drawable drawable, Object obj) {
        l(yt5Var, str, null, null, drawable, str2, 0, obj);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n = true;
        if (this.x) {
            this.a.H();
        }
        if (this.s) {
            this.b.H();
        }
        cn cnVar = this.e;
        if (cnVar != null) {
            cnVar.b(this);
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = false;
        if (this.x) {
            this.a.J();
        }
        if (this.s) {
            this.b.J();
        }
        cn cnVar = this.e;
        if (cnVar != null) {
            cnVar.o(this);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        ColorFilter colorFilter;
        cn cnVar = this.e;
        ImageReceiver imageReceiver = cnVar != null ? cnVar.k : this.a;
        if (imageReceiver != null) {
            if (cnVar != null && (colorFilter = this.f) != null) {
                cnVar.setColorFilter(colorFilter);
            }
            int i2 = this.c;
            if (i2 == -1 || (i = this.d) == -1) {
                imageReceiver.g0(0.0f, 0.0f, getWidth(), getHeight());
                if (this.s) {
                    this.b.g0(0.0f, 0.0f, getWidth(), getHeight());
                }
            } else if (this.w) {
                imageReceiver.g0(0.0f, 0.0f, i2, i);
                if (this.s) {
                    this.b.g0(0.0f, 0.0f, this.c, this.d);
                }
            } else {
                float width = (getWidth() - this.c) / 2;
                int height = getHeight();
                imageReceiver.g0(width, (height - r3) / 2, this.c, this.d);
                if (this.s) {
                    ImageReceiver imageReceiver2 = this.b;
                    float width2 = (getWidth() - this.c) / 2;
                    int height2 = getHeight();
                    imageReceiver2.g0(width2, (height2 - r4) / 2, this.c, this.d);
                }
            }
            imageReceiver.g(canvas);
            if (this.s) {
                this.b.g(canvas);
            }
        }
    }

    public final void p(String str, String str2, Drawable drawable) {
        l(yt5.g(str), str2, null, null, drawable, null, 0, null);
    }

    public final void q(yt5 yt5Var, String str, Drawable drawable, Object obj) {
        l(yt5Var, str, null, null, drawable, null, 0, obj);
    }

    public final void r() {
        this.a.m0(0, 0, true);
    }

    public final void s(int i, int i2, boolean z) {
        this.a.m0(i, i2, true);
    }

    public void setAnimatedEmojiDrawable(cn cnVar) {
        cn cnVar2 = this.e;
        if (cnVar2 == cnVar) {
            return;
        }
        if (this.n && cnVar2 != null) {
            cnVar2.o(this);
        }
        this.e = cnVar;
        if (this.n && cnVar != null) {
            cnVar.b(this);
        }
        invalidate();
    }

    public void setAspectFit(boolean z) {
        this.a.V0 = z;
    }

    public void setBlurAllowed(boolean z) {
        if (this.n) {
            vce.b("You should call setBlurAllowed(...) only when detached!");
            return;
        }
        this.s = z;
        if (z) {
            this.b = new ImageReceiver(null);
        }
    }

    public void setBlurredText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.H = null;
            return;
        }
        this.H = new qfe(charSequence, 16.5f, nm.o());
        if (this.J == null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.2f);
            nm.h(colorMatrix, -0.2f);
            this.J = new ColorMatrixColorFilter(colorMatrix);
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.a.r1 = colorFilter;
    }

    public void setEmojiColorFilter(ColorFilter colorFilter) {
        this.f = colorFilter;
        invalidate();
    }

    public void setHasBlur(boolean z) {
        if (z && !this.s) {
            vce.b("You should call setBlurAllowed(...) before calling setHasBlur(true)!");
            return;
        }
        this.r = z;
        if (!z) {
            if (this.b.m() != null && !this.b.m().isRecycled()) {
                this.b.m().recycle();
            }
            this.b.e0(null);
        }
        b();
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.a.d0(bitmap);
        f();
    }

    public void setImageDrawable(Drawable drawable) {
        this.a.e0(drawable);
        f();
    }

    public void setImageResource(int i) {
        this.a.e0(getResources().getDrawable(i));
        invalidate();
        f();
    }

    public void setLayerNum(int i) {
        this.a.k0(i);
    }

    public void setRoundRadius(int i) {
        this.a.o0(i);
        if (this.s) {
            this.b.o0(i);
        }
        invalidate();
    }

    public final void t(int i, int i2, int i3, int i4) {
        this.a.p0(i, i2, i3, i4);
        if (this.s) {
            this.b.p0(i, i2, i3, i4);
        }
        invalidate();
    }

    public final void u(int i, int i2) {
        this.c = i;
        this.d = i2;
        invalidate();
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a.s() || drawable == this.a.W || super.verifyDrawable(drawable);
    }
}
