// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hab extends q8b {
    public final /* synthetic */ iab P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hab(iab iabVar, Context context, rtb rtbVar) {
        super(rtbVar, context, false);
        this.P = iabVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        mab mabVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(mabVar.E1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(mabVar.E1, TLObject.FLAG_30));
    }
}
