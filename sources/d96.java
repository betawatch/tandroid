// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class d96 extends gd0 {
    public final /* synthetic */ a91 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d96(a91 a91Var, Context context) {
        super(context, false);
        this.e = a91Var;
    }

    @Override // gd0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(Math.min(3, ((f96) this.e.d).x) == 0 ? 0 : cq1.h(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
