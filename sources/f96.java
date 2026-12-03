// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class f96 extends hd0 {
    public final /* synthetic */ b91 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f96(b91 b91Var, Context context) {
        super(context, false);
        this.e = b91Var;
    }

    @Override // hd0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.M(Math.min(3, ((h96) this.e.d).x) == 0 ? 0 : dq1.i(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
