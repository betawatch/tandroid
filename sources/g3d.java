// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class g3d extends View {
    public final /* synthetic */ n3d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3d(n3d n3dVar, Context context) {
        super(context);
        this.a = n3dVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        n3d n3dVar = this.a;
        if (n3dVar.Z0 > 0.0f) {
            boolean z = n3dVar.Y0;
            float f = n3dVar.V0;
            float z2 = z ? j4c.z(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
            boolean z3 = n3dVar.Y0;
            float f2 = (z3 || z2 >= 1.0f) ? -1.0f : n3dVar.Z0 * 1.2f * z2;
            m3d m3dVar = n3dVar.T0;
            if (m3dVar == null || z2 >= 1.0f) {
                canvas2 = canvas;
            } else {
                float f3 = z3 ? 1.0f - z2 : 1.0f;
                canvas2 = canvas;
                n3dVar.t(canvas2, m3dVar, f3, f2, true);
            }
            m3d m3dVar2 = n3dVar.U0;
            if (m3dVar2 != null) {
                n3dVar.t(canvas2, m3dVar2, n3dVar.Y0 ? z2 : 1.0f, f2, false);
            }
        }
    }
}
