// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class quc extends View {
    public cva a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        cva cvaVar;
        if (this.b || (cvaVar = this.a) == null) {
            return;
        }
        cvaVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
