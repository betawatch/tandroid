// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class oj8 extends View {
    public final Drawable a;
    public final wn0 b;
    public final byte c;
    public pj8 d;

    /* JADX WARN: Multi-variable type inference failed */
    public oj8(Context context, int i) {
        super(context);
        this.b = new wn0(380L, this, q33.h);
        this.c = i;
        Drawable e = b50.e(context, R.drawable.outline_poll_attach_24);
        this.a = e;
        fwe.x(this, e, eve.i7, null, PorterDuff.Mode.SRC_IN);
    }

    public final void a(pj8 pj8Var, boolean z) {
        pj8 pj8Var2;
        pj8 pj8Var3;
        this.b.a(pj8Var != null, z);
        if (isAttachedToWindow() && (pj8Var3 = this.d) != null) {
            pj8Var3.b();
        }
        this.d = pj8Var;
        if (!isAttachedToWindow() || (pj8Var2 = this.d) == null) {
            return;
        }
        pj8Var2.a(this);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pj8 pj8Var = this.d;
        if (pj8Var != null) {
            pj8Var.a(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pj8 pj8Var = this.d;
        if (pj8Var != null) {
            pj8Var.b();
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
            int M = pm.M(f3);
            int width2 = (getWidth() - M) / 2;
            int height2 = (getHeight() - M) / 2;
            canvas.save();
            canvas.translate(width2, height2);
            canvas.scale(f, f, pm.M(f3) / 2.0f, pm.M(f3) / 2.0f);
            pj8 pj8Var = this.d;
            if (pj8Var != null) {
                pj8Var.c(canvas, pm.M(f3), pm.M(f3));
            }
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int M = pm.M(24.0f);
        int i5 = (i - M) / 2;
        int i6 = (i2 - M) / 2;
        this.a.setBounds(i5, i6, i5 + M, M + i6);
    }
}
