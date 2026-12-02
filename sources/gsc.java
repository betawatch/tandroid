// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
