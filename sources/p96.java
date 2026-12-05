// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class p96 extends hd0 {
    public final /* synthetic */ b91 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p96(b91 b91Var, Context context) {
        super(context, false);
        this.e = b91Var;
    }

    @Override // hd0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.M(Math.min(3, ((r96) this.e.d).x) == 0 ? 0 : cq1.i(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
