// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class em8 extends View {
    public final Drawable a;
    public final dn0 b;
    public final byte c;
    public fm8 d;

    /* JADX WARN: Multi-variable type inference failed */
    public em8(Context context, int i) {
        super(context);
        this.b = new dn0(380L, this, k63.h);
        this.c = i;
        Drawable e = a10.e(context, R.drawable.outline_poll_attach_24);
        this.a = e;
        uub.x(this, e, wtb.o7, null, PorterDuff.Mode.SRC_IN);
    }

    public final void a(fm8 fm8Var, boolean z) {
        fm8 fm8Var2;
        fm8 fm8Var3;
        this.b.a(fm8Var != null, z);
        if (isAttachedToWindow() && (fm8Var3 = this.d) != null) {
            fm8Var3.b();
        }
        this.d = fm8Var;
        if (!isAttachedToWindow() || (fm8Var2 = this.d) == null) {
            return;
        }
        fm8Var2.a(this);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        fm8 fm8Var = this.d;
        if (fm8Var != null) {
            fm8Var.a(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        fm8 fm8Var = this.d;
        if (fm8Var != null) {
            fm8Var.b();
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
            fm8 fm8Var = this.d;
            if (fm8Var != null) {
                fm8Var.c(canvas, pl.M(f3), pl.M(f3));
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
