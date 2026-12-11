// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class ewc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gwc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ewc(gwc gwcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = gwcVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        gwc gwcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = am.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                gwcVar.j(canvas, rectF, gwcVar.j0 ? -1 : gwcVar.k0, 1.0f);
                break;
            default:
                RectF rectF2 = am.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                gwcVar.e(canvas, rectF2, gwcVar.j0 ? -1 : gwcVar.k0, 1.0f);
                break;
        }
    }
}
