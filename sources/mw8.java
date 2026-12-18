// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mw8 extends View {
    public final Drawable a;
    public final fo0 b;
    public final byte c;
    public nw8 d;

    /* JADX WARN: Multi-variable type inference failed */
    public mw8(Context context, int i) {
        super(context);
        this.b = new fo0(380L, this, i83.h);
        this.c = i;
        Drawable e = y40.e(context, R.drawable.outline_poll_attach_24);
        this.a = e;
        m7c.x(this, e, j6c.i7, null, PorterDuff.Mode.SRC_IN);
    }

    public final void a(nw8 nw8Var, boolean z) {
        nw8 nw8Var2;
        nw8 nw8Var3;
        this.b.a(nw8Var != null, z);
        if (isAttachedToWindow() && (nw8Var3 = this.d) != null) {
            nw8Var3.b();
        }
        this.d = nw8Var;
        if (!isAttachedToWindow() || (nw8Var2 = this.d) == null) {
            return;
        }
        nw8Var2.a(this);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nw8 nw8Var = this.d;
        if (nw8Var != null) {
            nw8Var.a(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nw8 nw8Var = this.d;
        if (nw8Var != null) {
            nw8Var.b();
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
            int M = cm.M(f3);
            int width2 = (getWidth() - M) / 2;
            int height2 = (getHeight() - M) / 2;
            canvas.save();
            canvas.translate(width2, height2);
            canvas.scale(f, f, cm.M(f3) / 2.0f, cm.M(f3) / 2.0f);
            nw8 nw8Var = this.d;
            if (nw8Var != null) {
                nw8Var.c(canvas, cm.M(f3), cm.M(f3));
            }
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int M = cm.M(24.0f);
        int i5 = (i - M) / 2;
        int i6 = (i2 - M) / 2;
        this.a.setBounds(i5, i6, i5 + M, M + i6);
    }
}
