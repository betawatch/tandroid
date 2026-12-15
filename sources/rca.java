// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class rca extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tca b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rca(tca tcaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = tcaVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        tca tcaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(tcaVar.d.e), TLObject.FLAG_30));
                break;
            default:
                xca xcaVar = tcaVar.d;
                int i3 = xcaVar.y.J;
                if (i3 >= xcaVar.r.getPaddingTop() && !xcaVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                break;
        }
    }
}
