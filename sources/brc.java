// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class brc extends View {
    public rra a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        rra rraVar;
        if (this.b || (rraVar = this.a) == null) {
            return;
        }
        rraVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
