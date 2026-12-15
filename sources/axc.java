// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class axc extends View {
    public jxa a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        jxa jxaVar;
        if (this.b || (jxaVar = this.a) == null) {
            return;
        }
        jxaVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
