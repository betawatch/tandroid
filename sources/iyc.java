// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class iyc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kyc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iyc(kyc kycVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = kycVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        kyc kycVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                kycVar.j(canvas, rectF, kycVar.j0 ? -1 : kycVar.k0, 1.0f);
                break;
            default:
                RectF rectF2 = bm.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                kycVar.e(canvas, rectF2, kycVar.j0 ? -1 : kycVar.k0, 1.0f);
                break;
        }
    }
}
