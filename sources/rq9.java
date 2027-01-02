// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rq9 extends zm0 {
    public final RectF m0;

    public rq9(sq9 sq9Var) {
        super(sq9Var, sq9Var, sq9Var);
        this.m0 = new RectF();
    }

    @Override // zm0, android.graphics.drawable.Drawable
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
        w09.c(canvas, rectF, 0.0f, this.c / 255.0f);
        canvas.restore();
    }
}
