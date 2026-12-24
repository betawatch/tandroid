// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class fgd extends View {
    public final /* synthetic */ mgd a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fgd(mgd mgdVar, Context context) {
        super(context);
        this.a = mgdVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        mgd mgdVar = this.a;
        if (mgdVar.c1 > 0.0f) {
            boolean z = mgdVar.b1;
            float f = mgdVar.Y0;
            float B = z ? xyb.B(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
            boolean z2 = mgdVar.b1;
            float f2 = (z2 || B >= 1.0f) ? -1.0f : mgdVar.c1 * 1.2f * B;
            lgd lgdVar = mgdVar.W0;
            if (lgdVar == null || B >= 1.0f) {
                canvas2 = canvas;
            } else {
                float f3 = z2 ? 1.0f - B : 1.0f;
                canvas2 = canvas;
                mgdVar.t(canvas2, lgdVar, f3, f2, true);
            }
            lgd lgdVar2 = mgdVar.X0;
            if (lgdVar2 != null) {
                mgdVar.t(canvas2, lgdVar2, mgdVar.b1 ? B : 1.0f, f2, false);
            }
        }
    }
}
