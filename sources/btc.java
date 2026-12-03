// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
