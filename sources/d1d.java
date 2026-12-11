// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class d1d extends View {
    public final /* synthetic */ k1d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1d(k1d k1dVar, Context context) {
        super(context);
        this.a = k1dVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        k1d k1dVar = this.a;
        if (k1dVar.Z0 > 0.0f) {
            boolean z = k1dVar.Y0;
            float f = k1dVar.V0;
            float B = z ? gwb.B(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
            boolean z2 = k1dVar.Y0;
            float f2 = (z2 || B >= 1.0f) ? -1.0f : k1dVar.Z0 * 1.2f * B;
            j1d j1dVar = k1dVar.T0;
            if (j1dVar == null || B >= 1.0f) {
                canvas2 = canvas;
            } else {
                float f3 = z2 ? 1.0f - B : 1.0f;
                canvas2 = canvas;
                k1dVar.t(canvas2, j1dVar, f3, f2, true);
            }
            j1d j1dVar2 = k1dVar.U0;
            if (j1dVar2 != null) {
                k1dVar.t(canvas2, j1dVar2, k1dVar.Y0 ? B : 1.0f, f2, false);
            }
        }
    }
}
