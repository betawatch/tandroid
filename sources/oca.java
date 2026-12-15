// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class oca extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qca b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oca(qca qcaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = qcaVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        qca qcaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(qcaVar.d.e), TLObject.FLAG_30));
                break;
            default:
                uca ucaVar = qcaVar.d;
                int i3 = ucaVar.y.J;
                if (i3 >= ucaVar.r.getPaddingTop() && !ucaVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                break;
        }
    }
}
