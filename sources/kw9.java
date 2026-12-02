// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class kw9 extends gm0 {
    public final RectF j0;

    public kw9(lw9 lw9Var) {
        super(lw9Var, lw9Var, lw9Var);
        this.j0 = new RectF();
    }

    @Override // gm0, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Rect rect = this.S.m;
        if (rect.isEmpty() || this.c == 0) {
            return;
        }
        RectF rectF = this.j0;
        rectF.set(rect);
        canvas.save();
        canvas.clipPath(m());
        o49.c(canvas, rectF, 0.0f, this.c / 255.0f);
        canvas.restore();
    }
}
