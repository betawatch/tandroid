// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hi6 extends bf0 {
    public final /* synthetic */ za1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi6(za1 za1Var, Context context) {
        super(context, false);
        this.e = za1Var;
    }

    @Override // bf0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(Math.min(3, ((ji6) this.e.d).x) == 0 ? 0 : xr1.i(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
