// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class sn8 extends View {
    public final Drawable a;
    public final in0 b;
    public final byte c;
    public tn8 d;

    /* JADX WARN: Multi-variable type inference failed */
    public sn8(Context context, int i) {
        super(context);
        this.b = new in0(380L, this, n63.h);
        this.c = i;
        Drawable e = f10.e(context, R.drawable.outline_poll_attach_24);
        this.a = e;
        qwb.x(this, e, svb.o7, null, PorterDuff.Mode.SRC_IN);
    }

    public final void a(tn8 tn8Var, boolean z) {
        tn8 tn8Var2;
        tn8 tn8Var3;
        this.b.a(tn8Var != null, z);
        if (isAttachedToWindow() && (tn8Var3 = this.d) != null) {
            tn8Var3.b();
        }
        this.d = tn8Var;
        if (!isAttachedToWindow() || (tn8Var2 = this.d) == null) {
            return;
        }
        tn8Var2.a(this);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tn8 tn8Var = this.d;
        if (tn8Var != null) {
            tn8Var.a(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tn8 tn8Var = this.d;
        if (tn8Var != null) {
            tn8Var.b();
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
            int M = ul.M(f3);
            int width2 = (getWidth() - M) / 2;
            int height2 = (getHeight() - M) / 2;
            canvas.save();
            canvas.translate(width2, height2);
            canvas.scale(f, f, ul.M(f3) / 2.0f, ul.M(f3) / 2.0f);
            tn8 tn8Var = this.d;
            if (tn8Var != null) {
                tn8Var.c(canvas, ul.M(f3), ul.M(f3));
            }
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int M = ul.M(24.0f);
        int i5 = (i - M) / 2;
        int i6 = (i2 - M) / 2;
        this.a.setBounds(i5, i6, i5 + M, M + i6);
    }
}
