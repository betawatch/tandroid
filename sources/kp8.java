// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kp8 extends View {
    public final Drawable a;
    public final fo0 b;
    public final byte c;
    public lp8 d;

    /* JADX WARN: Multi-variable type inference failed */
    public kp8(Context context, int i) {
        super(context);
        this.b = new fo0(380L, this, h63.h);
        this.c = i;
        Drawable e = h50.e(context, R.drawable.outline_poll_attach_24);
        this.a = e;
        cke.x(this, e, aje.i7, null, PorterDuff.Mode.SRC_IN);
    }

    public final void a(lp8 lp8Var, boolean z) {
        lp8 lp8Var2;
        lp8 lp8Var3;
        this.b.a(lp8Var != null, z);
        if (isAttachedToWindow() && (lp8Var3 = this.d) != null) {
            lp8Var3.b();
        }
        this.d = lp8Var;
        if (!isAttachedToWindow() || (lp8Var2 = this.d) == null) {
            return;
        }
        lp8Var2.a(this);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lp8 lp8Var = this.d;
        if (lp8Var != null) {
            lp8Var.a(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lp8 lp8Var = this.d;
        if (lp8Var != null) {
            lp8Var.b();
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
            int M = nm.M(f3);
            int width2 = (getWidth() - M) / 2;
            int height2 = (getHeight() - M) / 2;
            canvas.save();
            canvas.translate(width2, height2);
            canvas.scale(f, f, nm.M(f3) / 2.0f, nm.M(f3) / 2.0f);
            lp8 lp8Var = this.d;
            if (lp8Var != null) {
                lp8Var.c(canvas, nm.M(f3), nm.M(f3));
            }
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int M = nm.M(24.0f);
        int i5 = (i - M) / 2;
        int i6 = (i2 - M) / 2;
        this.a.setBounds(i5, i6, i5 + M, M + i6);
    }
}
