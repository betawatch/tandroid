// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class jk8 extends View {
    public final Drawable a;
    public final fm0 b;
    public final byte c;
    public kk8 d;

    /* JADX WARN: Multi-variable type inference failed */
    public jk8(Context context, int i) {
        super(context);
        this.b = new fm0(380L, this, v43.h);
        this.c = i;
        Drawable e = b00.e(context, R.drawable.outline_poll_attach_24);
        this.a = e;
        vsb.x(this, e, xrb.o7, null, PorterDuff.Mode.SRC_IN);
    }

    public final void a(kk8 kk8Var, boolean z) {
        kk8 kk8Var2;
        kk8 kk8Var3;
        this.b.a(kk8Var != null, z);
        if (isAttachedToWindow() && (kk8Var3 = this.d) != null) {
            kk8Var3.b();
        }
        this.d = kk8Var;
        if (!isAttachedToWindow() || (kk8Var2 = this.d) == null) {
            return;
        }
        kk8Var2.a(this);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kk8 kk8Var = this.d;
        if (kk8Var != null) {
            kk8Var.a(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kk8 kk8Var = this.d;
        if (kk8Var != null) {
            kk8Var.b();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float f = this.b.e;
        if (f < 1.0f) {
            canvas.save();
            float f2 = 1.0f - f;
            canvas.scale(f2, f2, width, height);
            this.a.draw(canvas);
            canvas.restore();
        }
        if (f > 0.0f) {
            float f3 = this.c;
            int M = hl.M(f3);
            int width2 = (getWidth() - M) / 2;
            int height2 = (getHeight() - M) / 2;
            canvas.save();
            canvas.translate(width2, height2);
            canvas.scale(f, f, hl.M(f3) / 2.0f, hl.M(f3) / 2.0f);
            kk8 kk8Var = this.d;
            if (kk8Var != null) {
                kk8Var.c(canvas, hl.M(f3), hl.M(f3));
            }
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int M = hl.M(24.0f);
        int i5 = (i - M) / 2;
        int i6 = (i2 - M) / 2;
        this.a.setBounds(i5, i6, i5 + M, M + i6);
    }
}
