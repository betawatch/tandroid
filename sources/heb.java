// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class heb extends rcb {
    public final /* synthetic */ ieb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public heb(ieb iebVar, Context context, rxb rxbVar) {
        super(rxbVar, context, false);
        this.P = iebVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        meb mebVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(mebVar.E1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(mebVar.E1, TLObject.FLAG_30));
    }
}
