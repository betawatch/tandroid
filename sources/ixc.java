// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ixc extends View {
    public mxa a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        mxa mxaVar;
        if (this.b || (mxaVar = this.a) == null) {
            return;
        }
        mxaVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
