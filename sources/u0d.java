// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class u0d extends View {
    public nza a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        nza nzaVar;
        if (this.b || (nzaVar = this.a) == null) {
            return;
        }
        nzaVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
