// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class dm8 extends View {
    public final Drawable a;
    public final cn0 b;
    public final byte c;
    public em8 d;

    /* JADX WARN: Multi-variable type inference failed */
    public dm8(Context context, int i) {
        super(context);
        this.b = new cn0(380L, this, j63.h);
        this.c = i;
        Drawable e = z00.e(context, R.drawable.outline_poll_attach_24);
        this.a = e;
        uub.x(this, e, wtb.o7, null, PorterDuff.Mode.SRC_IN);
    }

    public final void a(em8 em8Var, boolean z) {
        em8 em8Var2;
        em8 em8Var3;
        this.b.a(em8Var != null, z);
        if (isAttachedToWindow() && (em8Var3 = this.d) != null) {
            em8Var3.b();
        }
        this.d = em8Var;
        if (!isAttachedToWindow() || (em8Var2 = this.d) == null) {
            return;
        }
        em8Var2.a(this);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        em8 em8Var = this.d;
        if (em8Var != null) {
            em8Var.a(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        em8 em8Var = this.d;
        if (em8Var != null) {
            em8Var.b();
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
            int M = ol.M(f3);
            int width2 = (getWidth() - M) / 2;
            int height2 = (getHeight() - M) / 2;
            canvas.save();
            canvas.translate(width2, height2);
            canvas.scale(f, f, ol.M(f3) / 2.0f, ol.M(f3) / 2.0f);
            em8 em8Var = this.d;
            if (em8Var != null) {
                em8Var.c(canvas, ol.M(f3), ol.M(f3));
            }
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int M = ol.M(24.0f);
        int i5 = (i - M) / 2;
        int i6 = (i2 - M) / 2;
        this.a.setBounds(i5, i6, i5 + M, M + i6);
    }
}
