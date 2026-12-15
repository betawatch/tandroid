// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class i3d extends View {
    public final /* synthetic */ p3d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3d(p3d p3dVar, Context context) {
        super(context);
        this.a = p3dVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        p3d p3dVar = this.a;
        if (p3dVar.Z0 > 0.0f) {
            boolean z = p3dVar.Y0;
            float f = p3dVar.V0;
            float z2 = z ? l4c.z(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
            boolean z3 = p3dVar.Y0;
            float f2 = (z3 || z2 >= 1.0f) ? -1.0f : p3dVar.Z0 * 1.2f * z2;
            o3d o3dVar = p3dVar.T0;
            if (o3dVar == null || z2 >= 1.0f) {
                canvas2 = canvas;
            } else {
                float f3 = z3 ? 1.0f - z2 : 1.0f;
                canvas2 = canvas;
                p3dVar.t(canvas2, o3dVar, f3, f2, true);
            }
            o3d o3dVar2 = p3dVar.U0;
            if (o3dVar2 != null) {
                p3dVar.t(canvas2, o3dVar2, p3dVar.Y0 ? z2 : 1.0f, f2, false);
            }
        }
    }
}
