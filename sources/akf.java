// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class akf extends View {
    public yva a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        yva yvaVar;
        if (this.b || (yvaVar = this.a) == null) {
            return;
        }
        yvaVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
