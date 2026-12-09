// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qvc extends View {
    public gwa a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        gwa gwaVar;
        if (this.b || (gwaVar = this.a) == null) {
            return;
        }
        gwaVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
