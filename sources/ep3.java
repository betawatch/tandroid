// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ep3 extends on {
    @Override // on, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(an.M(-2.0f), an.M(1.0f));
        super.draw(canvas);
        canvas.restore();
    }
}
