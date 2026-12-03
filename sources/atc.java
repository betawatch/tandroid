// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class atc extends View {
    public ota a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ota otaVar;
        if (this.b || (otaVar = this.a) == null) {
            return;
        }
        otaVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
