// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class e76 extends jd0 {
    public final /* synthetic */ d91 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e76(d91 d91Var, Context context) {
        super(context, false);
        this.e = d91Var;
    }

    @Override // jd0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(hm.L(Math.min(3, ((g76) this.e.d).x) == 0 ? 0 : bq1.h(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
