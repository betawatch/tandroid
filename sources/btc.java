// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class btc extends View {
    public pta a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        pta ptaVar;
        if (this.b || (ptaVar = this.a) == null) {
            return;
        }
        ptaVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
