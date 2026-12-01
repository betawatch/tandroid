// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class nl8 extends View {
    public final Drawable a;
    public final qm0 b;
    public final byte c;
    public ol8 d;

    /* JADX WARN: Multi-variable type inference failed */
    public nl8(Context context, int i) {
        super(context);
        this.b = new qm0(380L, this, q53.h);
        this.c = i;
        Drawable e = m00.e(context, R.drawable.outline_poll_attach_24);
        this.a = e;
        aub.x(this, e, ctb.o7, null, PorterDuff.Mode.SRC_IN);
    }

    public final void a(ol8 ol8Var, boolean z) {
        ol8 ol8Var2;
        ol8 ol8Var3;
        this.b.a(ol8Var != null, z);
        if (isAttachedToWindow() && (ol8Var3 = this.d) != null) {
            ol8Var3.b();
        }
        this.d = ol8Var;
        if (!isAttachedToWindow() || (ol8Var2 = this.d) == null) {
            return;
        }
        ol8Var2.a(this);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ol8 ol8Var = this.d;
        if (ol8Var != null) {
            ol8Var.a(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ol8 ol8Var = this.d;
        if (ol8Var != null) {
            ol8Var.b();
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
            int M = gl.M(f3);
            int width2 = (getWidth() - M) / 2;
            int height2 = (getHeight() - M) / 2;
            canvas.save();
            canvas.translate(width2, height2);
            canvas.scale(f, f, gl.M(f3) / 2.0f, gl.M(f3) / 2.0f);
            ol8 ol8Var = this.d;
            if (ol8Var != null) {
                ol8Var.c(canvas, gl.M(f3), gl.M(f3));
            }
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int M = gl.M(24.0f);
        int i5 = (i - M) / 2;
        int i6 = (i2 - M) / 2;
        this.a.setBounds(i5, i6, i5 + M, M + i6);
    }
}
