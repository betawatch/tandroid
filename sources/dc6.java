// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dc6 extends ie0 {
    public final /* synthetic */ u91 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc6(u91 u91Var, Context context) {
        super(context, false);
        this.e = u91Var;
    }

    @Override // ie0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(Math.min(3, ((fc6) this.e.d).x) == 0 ? 0 : mq1.i(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
