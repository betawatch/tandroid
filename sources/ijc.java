// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ijc extends pm {
    @Override // pm, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, bm.M(1.0f));
        super.draw(canvas);
        canvas.restore();
    }
}
