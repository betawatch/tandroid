// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class azc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ozc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ azc(ozc ozcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ozcVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ozc ozcVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                ozcVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - bm.M(24.0f)), TLObject.FLAG_30), 0);
                setMeasuredDimension(size, bm.M(36.0f) + ozcVar.f0.getMeasuredHeight());
                break;
            default:
                ozcVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ozcVar.e.getMeasuredHeight());
                break;
        }
    }
}
