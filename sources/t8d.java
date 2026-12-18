// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class t8d extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v8d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t8d(v8d v8dVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = v8dVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        v8d v8dVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = cm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                v8dVar.j(canvas, rectF, v8dVar.m0 ? -1 : v8dVar.n0, 1.0f);
                break;
            default:
                RectF rectF2 = cm.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                v8dVar.e(canvas, rectF2, v8dVar.m0 ? -1 : v8dVar.n0, 1.0f);
                break;
        }
    }
}
