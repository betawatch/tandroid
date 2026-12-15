// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class c89 extends eg9 {
    public l13 g3;
    public p89 h3;

    @Override // eg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        if (this.h3 != null) {
            canvas2 = canvas;
            i = canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        } else {
            canvas2 = canvas;
            i = -1;
        }
        l13 l13Var = this.g3;
        if (l13Var != null) {
            l13Var.x(canvas2);
        }
        super.dispatchDraw(canvas2);
        p89 p89Var = this.h3;
        if (p89Var != null) {
            p89Var.x(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}
