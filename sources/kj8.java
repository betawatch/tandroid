// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kj8 extends View {
    public final Drawable a;
    public final fn0 b;
    public final byte c;
    public lj8 d;

    /* JADX WARN: Multi-variable type inference failed */
    public kj8(Context context, int i) {
        super(context);
        this.b = new fn0(380L, this, r53.h);
        this.c = i;
        Drawable e = b10.e(context, R.drawable.outline_poll_attach_24);
        this.a = e;
        asb.x(this, e, brb.o7, null, PorterDuff.Mode.SRC_IN);
    }

    public final void a(lj8 lj8Var, boolean z) {
        lj8 lj8Var2;
        lj8 lj8Var3;
        this.b.a(lj8Var != null, z);
        if (isAttachedToWindow() && (lj8Var3 = this.d) != null) {
            lj8Var3.b();
        }
        this.d = lj8Var;
        if (!isAttachedToWindow() || (lj8Var2 = this.d) == null) {
            return;
        }
        lj8Var2.a(this);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lj8 lj8Var = this.d;
        if (lj8Var != null) {
            lj8Var.a(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lj8 lj8Var = this.d;
        if (lj8Var != null) {
            lj8Var.b();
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
            int L = hm.L(f3);
            int width2 = (getWidth() - L) / 2;
            int height2 = (getHeight() - L) / 2;
            canvas.save();
            canvas.translate(width2, height2);
            canvas.scale(f, f, hm.L(f3) / 2.0f, hm.L(f3) / 2.0f);
            lj8 lj8Var = this.d;
            if (lj8Var != null) {
                lj8Var.c(canvas, hm.L(f3), hm.L(f3));
            }
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int L = hm.L(24.0f);
        int i5 = (i - L) / 2;
        int i6 = (i2 - L) / 2;
        this.a.setBounds(i5, i6, i5 + L, L + i6);
    }
}
