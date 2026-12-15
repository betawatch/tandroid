// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class kyc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ myc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kyc(myc mycVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = mycVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        myc mycVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                mycVar.j(canvas, rectF, mycVar.j0 ? -1 : mycVar.k0, 1.0f);
                break;
            default:
                RectF rectF2 = bm.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                mycVar.e(canvas, rectF2, mycVar.j0 ? -1 : mycVar.k0, 1.0f);
                break;
        }
    }
}
