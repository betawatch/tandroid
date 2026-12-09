// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class nwc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pwc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nwc(pwc pwcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = pwcVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        pwc pwcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                pwcVar.j(canvas, rectF, pwcVar.j0 ? -1 : pwcVar.k0, 1.0f);
                break;
            default:
                RectF rectF2 = bm.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                pwcVar.e(canvas, rectF2, pwcVar.j0 ? -1 : pwcVar.k0, 1.0f);
                break;
        }
    }
}
