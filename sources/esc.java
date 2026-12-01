// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class esc extends View {
    public vsa a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        vsa vsaVar;
        if (this.b || (vsaVar = this.a) == null) {
            return;
        }
        vsaVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
