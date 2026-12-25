// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class um3 extends qn {
    @Override // qn, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(cn.M(-2.0f), cn.M(1.0f));
        super.draw(canvas);
        canvas.restore();
    }
}
