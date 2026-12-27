// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ote extends View {
    public a7b a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a7b a7bVar;
        if (this.b || (a7bVar = this.a) == null) {
            return;
        }
        a7bVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
