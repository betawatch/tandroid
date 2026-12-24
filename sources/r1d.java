// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class r1d extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t1d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r1d(t1d t1dVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = t1dVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        t1d t1dVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                t1dVar.j(canvas, rectF, t1dVar.j0 ? -1 : t1dVar.k0, 1.0f);
                break;
            default:
                RectF rectF2 = bm.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                t1dVar.e(canvas, rectF2, t1dVar.j0 ? -1 : t1dVar.k0, 1.0f);
                break;
        }
    }
}
