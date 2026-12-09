// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class rba extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tba b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rba(tba tbaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = tbaVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        tba tbaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(tbaVar.d.e), TLObject.FLAG_30));
                break;
            default:
                xba xbaVar = tbaVar.d;
                int i3 = xbaVar.y.J;
                if (i3 >= xbaVar.r.getPaddingTop() && !xbaVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                break;
        }
    }
}
