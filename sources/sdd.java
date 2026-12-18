// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class sdd extends View {
    public final /* synthetic */ zdd a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sdd(zdd zddVar, Context context) {
        super(context);
        this.a = zddVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        zdd zddVar = this.a;
        if (zddVar.c1 > 0.0f) {
            boolean z = zddVar.b1;
            float f = zddVar.Y0;
            float B = z ? cyb.B(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
            boolean z2 = zddVar.b1;
            float f2 = (z2 || B >= 1.0f) ? -1.0f : zddVar.c1 * 1.2f * B;
            ydd yddVar = zddVar.W0;
            if (yddVar == null || B >= 1.0f) {
                canvas2 = canvas;
            } else {
                float f3 = z2 ? 1.0f - B : 1.0f;
                canvas2 = canvas;
                zddVar.t(canvas2, yddVar, f3, f2, true);
            }
            ydd yddVar2 = zddVar.X0;
            if (yddVar2 != null) {
                zddVar.t(canvas2, yddVar2, zddVar.b1 ? B : 1.0f, f2, false);
            }
        }
    }
}
