// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class m0d extends View {
    public final /* synthetic */ t0d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0d(t0d t0dVar, Context context) {
        super(context);
        this.a = t0dVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        t0d t0dVar = this.a;
        if (t0dVar.Z0 > 0.0f) {
            boolean z = t0dVar.Y0;
            float f = t0dVar.V0;
            float B = z ? wub.B(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
            boolean z2 = t0dVar.Y0;
            float f2 = (z2 || B >= 1.0f) ? -1.0f : t0dVar.Z0 * 1.2f * B;
            s0d s0dVar = t0dVar.T0;
            if (s0dVar == null || B >= 1.0f) {
                canvas2 = canvas;
            } else {
                float f3 = z2 ? 1.0f - B : 1.0f;
                canvas2 = canvas;
                t0dVar.t(canvas2, s0dVar, f3, f2, true);
            }
            s0d s0dVar2 = t0dVar.U0;
            if (s0dVar2 != null) {
                t0dVar.t(canvas2, s0dVar2, t0dVar.Y0 ? B : 1.0f, f2, false);
            }
        }
    }
}
