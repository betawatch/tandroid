// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class nze extends View {
    public final /* synthetic */ uze a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nze(uze uzeVar, Context context) {
        super(context);
        this.a = uzeVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        uze uzeVar = this.a;
        if (uzeVar.c1 > 0.0f) {
            boolean z = uzeVar.b1;
            float f = uzeVar.Y0;
            float B = z ? ayb.B(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
            boolean z2 = uzeVar.b1;
            float f2 = (z2 || B >= 1.0f) ? -1.0f : uzeVar.c1 * 1.2f * B;
            tze tzeVar = uzeVar.W0;
            if (tzeVar == null || B >= 1.0f) {
                canvas2 = canvas;
            } else {
                float f3 = z2 ? 1.0f - B : 1.0f;
                canvas2 = canvas;
                uzeVar.t(canvas2, tzeVar, f3, f2, true);
            }
            tze tzeVar2 = uzeVar.X0;
            if (tzeVar2 != null) {
                uzeVar.t(canvas2, tzeVar2, uzeVar.b1 ? B : 1.0f, f2, false);
            }
        }
    }
}
