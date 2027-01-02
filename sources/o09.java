// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o09 extends a89 {
    public cy2 i3;
    public c19 j3;

    @Override // a89, android.view.ViewGroup, android.view.View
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
        cy2 cy2Var = this.i3;
        if (cy2Var != null) {
            cy2Var.x(canvas2);
        }
        super.dispatchDraw(canvas2);
        c19 c19Var = this.j3;
        if (c19Var != null) {
            c19Var.x(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}
