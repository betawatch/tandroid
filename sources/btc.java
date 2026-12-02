// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
