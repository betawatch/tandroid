// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class sgc extends TextView {
    public boolean a;
    public final zm b;
    public xj2 c;

    public sgc(Activity activity) {
        super(activity);
        this.b = new zm(this, 0L, 350L, n63.h);
    }

    public final void a(boolean z, boolean z2) {
        this.a = z;
        boolean z3 = true;
        if (!z2) {
            this.b.f(z, true);
        }
        if (!isPressed() && !z) {
            z3 = false;
        }
        super.setPressed(z3);
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.b.d(this.a);
        if (d <= 0.0f) {
            super.onDraw(canvas);
            return;
        }
        if (d < 1.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - d) * 255.0f), 31);
            float f = 1.0f - (0.2f * d);
            canvas2.scale(f, f, getWidth() / 2.0f, getHeight() / 2.0f);
            canvas2.translate(0.0f, ul.M(-12.0f) * d);
            super.onDraw(canvas2);
            canvas2.restore();
        } else {
            canvas2 = canvas;
        }
        if (this.c == null) {
            xj2 xj2Var = new xj2(ul.M(16.0f), ul.M(2.0f), getCurrentTextColor());
            this.c = xj2Var;
            xj2Var.setCallback(this);
        }
        this.c.b(getCurrentTextColor());
        float f2 = 1.0f - d;
        this.c.setBounds(getWidth() / 2, (getHeight() / 2) + ((int) (ul.M(12.0f) * f2)), getWidth() / 2, (getHeight() / 2) + ((int) (f2 * ul.M(12.0f))));
        this.c.setAlpha((int) (d * 255.0f));
        this.c.draw(canvas2);
        invalidate();
    }

    @Override // android.view.View
    public final void setPressed(boolean z) {
        super.setPressed(z || this.a);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}
