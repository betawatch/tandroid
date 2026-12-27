// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class uw8 extends View {
    public final Drawable a;
    public final bp0 b;
    public final byte c;
    public vw8 d;

    /* JADX WARN: Multi-variable type inference failed */
    public uw8(Context context, int i) {
        super(context);
        this.b = new bp0(380L, this, c93.h);
        this.c = i;
        Drawable e = w50.e(context, R.drawable.outline_poll_attach_24);
        this.a = e;
        hrd.x(this, e, fqd.i7, null, PorterDuff.Mode.SRC_IN);
    }

    public final void a(vw8 vw8Var, boolean z) {
        vw8 vw8Var2;
        vw8 vw8Var3;
        this.b.a(vw8Var != null, z);
        if (isAttachedToWindow() && (vw8Var3 = this.d) != null) {
            vw8Var3.b();
        }
        this.d = vw8Var;
        if (!isAttachedToWindow() || (vw8Var2 = this.d) == null) {
            return;
        }
        vw8Var2.a(this);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        vw8 vw8Var = this.d;
        if (vw8Var != null) {
            vw8Var.a(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        vw8 vw8Var = this.d;
        if (vw8Var != null) {
            vw8Var.b();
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
            int M = an.M(f3);
            int width2 = (getWidth() - M) / 2;
            int height2 = (getHeight() - M) / 2;
            canvas.save();
            canvas.translate(width2, height2);
            canvas.scale(f, f, an.M(f3) / 2.0f, an.M(f3) / 2.0f);
            vw8 vw8Var = this.d;
            if (vw8Var != null) {
                vw8Var.c(canvas, an.M(f3), an.M(f3));
            }
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int M = an.M(24.0f);
        int i5 = (i - M) / 2;
        int i6 = (i2 - M) / 2;
        this.a.setBounds(i5, i6, i5 + M, M + i6);
    }
}
