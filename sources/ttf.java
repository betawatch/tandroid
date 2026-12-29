// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ttf extends View {
    public final /* synthetic */ auf a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ttf(auf aufVar, Context context) {
        super(context);
        this.a = aufVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        auf aufVar = this.a;
        if (aufVar.c1 > 0.0f) {
            boolean z = aufVar.b1;
            float f = aufVar.Y0;
            float B = z ? mob.B(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
            boolean z2 = aufVar.b1;
            float f2 = (z2 || B >= 1.0f) ? -1.0f : aufVar.c1 * 1.2f * B;
            ztf ztfVar = aufVar.W0;
            if (ztfVar == null || B >= 1.0f) {
                canvas2 = canvas;
            } else {
                float f3 = z2 ? 1.0f - B : 1.0f;
                canvas2 = canvas;
                aufVar.t(canvas2, ztfVar, f3, f2, true);
            }
            ztf ztfVar2 = aufVar.X0;
            if (ztfVar2 != null) {
                aufVar.t(canvas2, ztfVar2, aufVar.b1 ? B : 1.0f, f2, false);
            }
        }
    }
}
