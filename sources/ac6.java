// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ac6 extends sd0 {
    public final /* synthetic */ p91 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac6(p91 p91Var, Context context) {
        super(context, false);
        this.e = p91Var;
    }

    @Override // sd0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(Math.min(3, ((cc6) this.e.d).x) == 0 ? 0 : ds1.l(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
