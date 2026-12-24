// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class u0d extends View {
    public nza a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        nza nzaVar;
        if (this.b || (nzaVar = this.a) == null) {
            return;
        }
        nzaVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
