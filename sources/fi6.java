// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fi6 extends bf0 {
    public final /* synthetic */ ya1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi6(ya1 ya1Var, Context context) {
        super(context, false);
        this.e = ya1Var;
    }

    @Override // bf0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(Math.min(3, ((hi6) this.e.d).x) == 0 ? 0 : wr1.i(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
