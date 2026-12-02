// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class byc extends View {
    public final /* synthetic */ iyc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public byc(iyc iycVar, Context context) {
        super(context);
        this.a = iycVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        iyc iycVar = this.a;
        if (iycVar.Z0 > 0.0f) {
            boolean z = iycVar.Y0;
            float f = iycVar.V0;
            float B = z ? psb.B(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
            boolean z2 = iycVar.Y0;
            float f2 = (z2 || B >= 1.0f) ? -1.0f : iycVar.Z0 * 1.2f * B;
            hyc hycVar = iycVar.T0;
            if (hycVar == null || B >= 1.0f) {
                canvas2 = canvas;
            } else {
                float f3 = z2 ? 1.0f - B : 1.0f;
                canvas2 = canvas;
                iycVar.t(canvas2, hycVar, f3, f2, true);
            }
            hyc hycVar2 = iycVar.U0;
            if (hycVar2 != null) {
                iycVar.t(canvas2, hycVar2, iycVar.Y0 ? B : 1.0f, f2, false);
            }
        }
    }
}
