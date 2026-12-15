// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lxc extends View {
    public nxa a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        nxa nxaVar;
        if (this.b || (nxaVar = this.a) == null) {
            return;
        }
        nxaVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
