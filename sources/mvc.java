// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class mvc extends View {
    public final /* synthetic */ tvc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mvc(tvc tvcVar, Context context) {
        super(context);
        this.a = tvcVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        tvc tvcVar = this.a;
        if (tvcVar.Z0 > 0.0f) {
            boolean z = tvcVar.Y0;
            float f = tvcVar.V0;
            float B = z ? mqb.B(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
            boolean z2 = tvcVar.Y0;
            float f2 = (z2 || B >= 1.0f) ? -1.0f : tvcVar.Z0 * 1.2f * B;
            svc svcVar = tvcVar.T0;
            if (svcVar == null || B >= 1.0f) {
                canvas2 = canvas;
            } else {
                float f3 = z2 ? 1.0f - B : 1.0f;
                canvas2 = canvas;
                tvcVar.t(canvas2, svcVar, f3, f2, true);
            }
            svc svcVar2 = tvcVar.U0;
            if (svcVar2 != null) {
                tvcVar.t(canvas2, svcVar2, tvcVar.Y0 ? B : 1.0f, f2, false);
            }
        }
    }
}
