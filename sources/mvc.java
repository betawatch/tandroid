// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class mvc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ovc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mvc(ovc ovcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ovcVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        ovc ovcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = pl.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                ovcVar.j(canvas, rectF, ovcVar.j0 ? -1 : ovcVar.k0, 1.0f);
                break;
            default:
                RectF rectF2 = pl.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                ovcVar.e(canvas, rectF2, ovcVar.j0 ? -1 : ovcVar.k0, 1.0f);
                break;
        }
    }
}
