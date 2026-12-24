// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class mc6 extends sd0 {
    public final /* synthetic */ m91 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc6(m91 m91Var, Context context) {
        super(context, false);
        this.e = m91Var;
    }

    @Override // sd0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(Math.min(3, ((oc6) this.e.d).x) == 0 ? 0 : xr1.l(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
