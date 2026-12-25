// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class li6 extends df0 {
    public final /* synthetic */ db1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li6(db1 db1Var, Context context) {
        super(context, false);
        this.e = db1Var;
    }

    @Override // df0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(Math.min(3, ((ni6) this.e.d).x) == 0 ? 0 : bs1.i(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
