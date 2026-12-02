// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class gsc extends View {
    public wsa a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        wsa wsaVar;
        if (this.b || (wsaVar = this.a) == null) {
            return;
        }
        wsaVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
