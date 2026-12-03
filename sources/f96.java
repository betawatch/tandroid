// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class f96 extends hd0 {
    public final /* synthetic */ b91 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f96(b91 b91Var, Context context) {
        super(context, false);
        this.e = b91Var;
    }

    @Override // hd0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.M(Math.min(3, ((h96) this.e.d).x) == 0 ? 0 : dq1.i(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
