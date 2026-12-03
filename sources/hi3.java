// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class hi3 extends dm {
    @Override // dm, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(pl.M(-2.0f), pl.M(1.0f));
        super.draw(canvas);
        canvas.restore();
    }
}
