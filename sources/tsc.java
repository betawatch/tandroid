// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tsc extends TextView {
    public boolean a;
    public final io b;
    public rm2 c;

    public tsc(Activity activity) {
        super(activity);
        this.b = new io(this, 0L, 350L, k93.h);
    }

    public final void a(boolean z, boolean z2) {
        this.a = z;
        boolean z3 = true;
        if (!z2) {
            this.b.g(z, true);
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
        float e = this.b.e(this.a);
        if (e <= 0.0f) {
            super.onDraw(canvas);
            return;
        }
        if (e < 1.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - e) * 255.0f), 31);
            float f = 1.0f - (0.2f * e);
            canvas2.scale(f, f, getWidth() / 2.0f, getHeight() / 2.0f);
            canvas2.translate(0.0f, cn.M(-12.0f) * e);
            super.onDraw(canvas2);
            canvas2.restore();
        } else {
            canvas2 = canvas;
        }
        if (this.c == null) {
            rm2 rm2Var = new rm2(cn.M(16.0f), cn.M(2.0f), getCurrentTextColor());
            this.c = rm2Var;
            rm2Var.setCallback(this);
        }
        this.c.b(getCurrentTextColor());
        float f2 = 1.0f - e;
        this.c.setBounds(getWidth() / 2, (getHeight() / 2) + ((int) (cn.M(12.0f) * f2)), getWidth() / 2, (getHeight() / 2) + ((int) (f2 * cn.M(12.0f))));
        this.c.setAlpha((int) (e * 255.0f));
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
