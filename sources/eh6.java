// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class eh6 extends de0 {
    public final /* synthetic */ ga1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eh6(ga1 ga1Var, Context context) {
        super(context, false);
        this.e = ga1Var;
    }

    @Override // de0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cm.M(Math.min(3, ((gh6) this.e.d).x) == 0 ? 0 : fr1.i(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
