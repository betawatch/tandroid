// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class j86 extends tc0 {
    public final /* synthetic */ o81 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j86(o81 o81Var, Context context) {
        super(context, false);
        this.e = o81Var;
    }

    @Override // tc0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(Math.min(3, ((l86) this.e.d).x) == 0 ? 0 : pp1.h(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
