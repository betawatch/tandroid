// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class ayc extends View {
    public final /* synthetic */ hyc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ayc(hyc hycVar, Context context) {
        super(context);
        this.a = hycVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        hyc hycVar = this.a;
        if (hycVar.Z0 > 0.0f) {
            boolean z = hycVar.Y0;
            float f = hycVar.V0;
            float B = z ? nsb.B(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
            boolean z2 = hycVar.Y0;
            float f2 = (z2 || B >= 1.0f) ? -1.0f : hycVar.Z0 * 1.2f * B;
            gyc gycVar = hycVar.T0;
            if (gycVar == null || B >= 1.0f) {
                canvas2 = canvas;
            } else {
                float f3 = z2 ? 1.0f - B : 1.0f;
                canvas2 = canvas;
                hycVar.t(canvas2, gycVar, f3, f2, true);
            }
            gyc gycVar2 = hycVar.U0;
            if (gycVar2 != null) {
                hycVar.t(canvas2, gycVar2, hycVar.Y0 ? B : 1.0f, f2, false);
            }
        }
    }
}
