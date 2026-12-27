// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class om3 extends on {
    @Override // on, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(an.M(-2.0f), an.M(1.0f));
        super.draw(canvas);
        canvas.restore();
    }
}
