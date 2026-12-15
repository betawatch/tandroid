// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class gyc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iyc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gyc(iyc iycVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = iycVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        iyc iycVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                iycVar.j(canvas, rectF, iycVar.j0 ? -1 : iycVar.k0, 1.0f);
                break;
            default:
                RectF rectF2 = bm.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                iycVar.e(canvas, rectF2, iycVar.j0 ? -1 : iycVar.k0, 1.0f);
                break;
        }
    }
}
