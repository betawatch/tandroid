// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dy9 extends lm0 {
    public final RectF l0;

    public dy9(ey9 ey9Var) {
        super(ey9Var, ey9Var, ey9Var);
        this.l0 = new RectF();
    }

    @Override // lm0, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Rect rect = this.T.m;
        if (rect.isEmpty() || this.c == 0) {
            return;
        }
        RectF rectF = this.l0;
        rectF.set(rect);
        canvas.save();
        canvas.clipPath(m());
        h69.c(canvas, rectF, 0.0f, this.c / 255.0f);
        canvas.restore();
    }
}
