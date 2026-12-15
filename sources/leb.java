// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class leb extends vcb {
    public final /* synthetic */ meb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public leb(meb mebVar, Context context, ayb aybVar) {
        super(aybVar, context, false);
        this.P = mebVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        qeb qebVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(qebVar.E1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(qebVar.E1, TLObject.FLAG_30));
    }
}
