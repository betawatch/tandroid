// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ln8 extends View {
    public final Drawable a;
    public final dn0 b;
    public final byte c;
    public mn8 d;

    /* JADX WARN: Multi-variable type inference failed */
    public ln8(Context context, int i) {
        super(context);
        this.b = new dn0(380L, this, j63.h);
        this.c = i;
        Drawable e = a10.e(context, R.drawable.outline_poll_attach_24);
        this.a = e;
        jwb.x(this, e, lvb.o7, null, PorterDuff.Mode.SRC_IN);
    }

    public final void a(mn8 mn8Var, boolean z) {
        mn8 mn8Var2;
        mn8 mn8Var3;
        this.b.a(mn8Var != null, z);
        if (isAttachedToWindow() && (mn8Var3 = this.d) != null) {
            mn8Var3.b();
        }
        this.d = mn8Var;
        if (!isAttachedToWindow() || (mn8Var2 = this.d) == null) {
            return;
        }
        mn8Var2.a(this);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        mn8 mn8Var = this.d;
        if (mn8Var != null) {
            mn8Var.a(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        mn8 mn8Var = this.d;
        if (mn8Var != null) {
            mn8Var.b();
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
            int M = pl.M(f3);
            int width2 = (getWidth() - M) / 2;
            int height2 = (getHeight() - M) / 2;
            canvas.save();
            canvas.translate(width2, height2);
            canvas.scale(f, f, pl.M(f3) / 2.0f, pl.M(f3) / 2.0f);
            mn8 mn8Var = this.d;
            if (mn8Var != null) {
                mn8Var.c(canvas, pl.M(f3), pl.M(f3));
            }
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int M = pl.M(24.0f);
        int i5 = (i - M) / 2;
        int i6 = (i2 - M) / 2;
        this.a.setBounds(i5, i6, i5 + M, M + i6);
    }
}
