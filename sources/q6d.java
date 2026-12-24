// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class q6d extends View {
    public final /* synthetic */ x6d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6d(x6d x6dVar, Context context) {
        super(context);
        this.a = x6dVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        x6d x6dVar = this.a;
        if (x6dVar.Z0 > 0.0f) {
            boolean z = x6dVar.Y0;
            float f = x6dVar.V0;
            float B = z ? m0c.B(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
            boolean z2 = x6dVar.Y0;
            float f2 = (z2 || B >= 1.0f) ? -1.0f : x6dVar.Z0 * 1.2f * B;
            w6d w6dVar = x6dVar.T0;
            if (w6dVar == null || B >= 1.0f) {
                canvas2 = canvas;
            } else {
                float f3 = z2 ? 1.0f - B : 1.0f;
                canvas2 = canvas;
                x6dVar.t(canvas2, w6dVar, f3, f2, true);
            }
            w6d w6dVar2 = x6dVar.U0;
            if (w6dVar2 != null) {
                x6dVar.t(canvas2, w6dVar2, x6dVar.Y0 ? B : 1.0f, f2, false);
            }
        }
    }
}
