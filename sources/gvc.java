// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gvc extends View {
    public awa a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        awa awaVar;
        if (this.b || (awaVar = this.a) == null) {
            return;
        }
        awaVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
