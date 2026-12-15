// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nxc extends View {
    public pxa a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        pxa pxaVar;
        if (this.b || (pxaVar = this.a) == null) {
            return;
        }
        pxaVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
