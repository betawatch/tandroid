// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bqc extends View {
    public sqa a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        sqa sqaVar;
        if (this.b || (sqaVar = this.a) == null) {
            return;
        }
        sqaVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
