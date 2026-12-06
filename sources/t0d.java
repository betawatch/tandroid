// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class t0d extends View {
    public final /* synthetic */ a1d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0d(a1d a1dVar, Context context) {
        super(context);
        this.a = a1dVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        a1d a1dVar = this.a;
        if (a1dVar.Z0 > 0.0f) {
            boolean z = a1dVar.Y0;
            float f = a1dVar.V0;
            float B = z ? pvb.B(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
            boolean z2 = a1dVar.Y0;
            float f2 = (z2 || B >= 1.0f) ? -1.0f : a1dVar.Z0 * 1.2f * B;
            z0d z0dVar = a1dVar.T0;
            if (z0dVar == null || B >= 1.0f) {
                canvas2 = canvas;
            } else {
                float f3 = z2 ? 1.0f - B : 1.0f;
                canvas2 = canvas;
                a1dVar.t(canvas2, z0dVar, f3, f2, true);
            }
            z0d z0dVar2 = a1dVar.U0;
            if (z0dVar2 != null) {
                a1dVar.t(canvas2, z0dVar2, a1dVar.Y0 ? B : 1.0f, f2, false);
            }
        }
    }
}
