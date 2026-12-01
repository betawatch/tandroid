// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class gsc extends View {
    public wsa a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        wsa wsaVar;
        if (this.b || (wsaVar = this.a) == null) {
            return;
        }
        wsaVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
