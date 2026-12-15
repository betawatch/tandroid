// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class k3d extends View {
    public final /* synthetic */ r3d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3d(r3d r3dVar, Context context) {
        super(context);
        this.a = r3dVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        r3d r3dVar = this.a;
        if (r3dVar.Z0 > 0.0f) {
            boolean z = r3dVar.Y0;
            float f = r3dVar.V0;
            float z2 = z ? n4c.z(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
            boolean z3 = r3dVar.Y0;
            float f2 = (z3 || z2 >= 1.0f) ? -1.0f : r3dVar.Z0 * 1.2f * z2;
            q3d q3dVar = r3dVar.T0;
            if (q3dVar == null || z2 >= 1.0f) {
                canvas2 = canvas;
            } else {
                float f3 = z3 ? 1.0f - z2 : 1.0f;
                canvas2 = canvas;
                r3dVar.t(canvas2, q3dVar, f3, f2, true);
            }
            q3d q3dVar2 = r3dVar.U0;
            if (q3dVar2 != null) {
                r3dVar.t(canvas2, q3dVar2, r3dVar.Y0 ? z2 : 1.0f, f2, false);
            }
        }
    }
}
