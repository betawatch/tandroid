// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class iad extends View {
    public h7b a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        h7b h7bVar;
        if (this.b || (h7bVar = this.a) == null) {
            return;
        }
        h7bVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
