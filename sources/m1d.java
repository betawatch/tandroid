// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class m1d extends View {
    public final /* synthetic */ t1d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1d(t1d t1dVar, Context context) {
        super(context);
        this.a = t1dVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        t1d t1dVar = this.a;
        if (t1dVar.Z0 > 0.0f) {
            boolean z = t1dVar.Y0;
            float f = t1dVar.V0;
            float B = z ? kwb.B(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
            boolean z2 = t1dVar.Y0;
            float f2 = (z2 || B >= 1.0f) ? -1.0f : t1dVar.Z0 * 1.2f * B;
            s1d s1dVar = t1dVar.T0;
            if (s1dVar == null || B >= 1.0f) {
                canvas2 = canvas;
            } else {
                float f3 = z2 ? 1.0f - B : 1.0f;
                canvas2 = canvas;
                t1dVar.t(canvas2, s1dVar, f3, f2, true);
            }
            s1d s1dVar2 = t1dVar.U0;
            if (s1dVar2 != null) {
                t1dVar.t(canvas2, s1dVar2, t1dVar.Y0 ? B : 1.0f, f2, false);
            }
        }
    }
}
