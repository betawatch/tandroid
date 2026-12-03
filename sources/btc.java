// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
