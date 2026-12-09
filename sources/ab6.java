// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ab6 extends rd0 {
    public final /* synthetic */ m91 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab6(m91 m91Var, Context context) {
        super(context, false);
        this.e = m91Var;
    }

    @Override // rd0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(Math.min(3, ((cb6) this.e.d).x) == 0 ? 0 : nq1.j(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
