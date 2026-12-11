// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class po8 extends View {
    public final Drawable a;
    public final on0 b;
    public final byte c;
    public qo8 d;

    /* JADX WARN: Multi-variable type inference failed */
    public po8(Context context, int i) {
        super(context);
        this.b = new on0(380L, this, r63.h);
        this.c = i;
        Drawable e = j10.e(context, R.drawable.outline_poll_attach_24);
        this.a = e;
        hxb.x(this, e, jwb.o7, null, PorterDuff.Mode.SRC_IN);
    }

    public final void a(qo8 qo8Var, boolean z) {
        qo8 qo8Var2;
        qo8 qo8Var3;
        this.b.a(qo8Var != null, z);
        if (isAttachedToWindow() && (qo8Var3 = this.d) != null) {
            qo8Var3.b();
        }
        this.d = qo8Var;
        if (!isAttachedToWindow() || (qo8Var2 = this.d) == null) {
            return;
        }
        qo8Var2.a(this);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qo8 qo8Var = this.d;
        if (qo8Var != null) {
            qo8Var.a(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        qo8 qo8Var = this.d;
        if (qo8Var != null) {
            qo8Var.b();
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
            int M = am.M(f3);
            int width2 = (getWidth() - M) / 2;
            int height2 = (getHeight() - M) / 2;
            canvas.save();
            canvas.translate(width2, height2);
            canvas.scale(f, f, am.M(f3) / 2.0f, am.M(f3) / 2.0f);
            qo8 qo8Var = this.d;
            if (qo8Var != null) {
                qo8Var.c(canvas, am.M(f3), am.M(f3));
            }
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int M = am.M(24.0f);
        int i5 = (i - M) / 2;
        int i6 = (i2 - M) / 2;
        this.a.setBounds(i5, i6, i5 + M, M + i6);
    }
}
