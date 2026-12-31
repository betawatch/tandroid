// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class av9 extends cn0 {
    public final RectF m0;

    public av9(bv9 bv9Var) {
        super(bv9Var, bv9Var, bv9Var);
        this.m0 = new RectF();
    }

    @Override // cn0, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Rect rect = this.V.m;
        if (rect.isEmpty() || this.c == 0) {
            return;
        }
        RectF rectF = this.m0;
        rectF.set(rect);
        canvas.save();
        canvas.clipPath(m());
        g49.c(canvas, rectF, 0.0f, this.c / 255.0f);
        canvas.restore();
    }
}
