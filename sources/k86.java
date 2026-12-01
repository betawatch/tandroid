// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class k86 extends tc0 {
    public final /* synthetic */ o81 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k86(o81 o81Var, Context context) {
        super(context, false);
        this.e = o81Var;
    }

    @Override // tc0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(Math.min(3, ((m86) this.e.d).x) == 0 ? 0 : pp1.h(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
