// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sg9 extends uo9 {
    public s33 i3;
    public gh9 j3;

    @Override // uo9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        if (this.j3 != null) {
            canvas2 = canvas;
            i = canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        } else {
            canvas2 = canvas;
            i = -1;
        }
        s33 s33Var = this.i3;
        if (s33Var != null) {
            s33Var.x(canvas2);
        }
        super.dispatchDraw(canvas2);
        gh9 gh9Var = this.j3;
        if (gh9Var != null) {
            gh9Var.x(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}
