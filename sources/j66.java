// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class j66 extends jc0 {
    public final /* synthetic */ c81 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j66(c81 c81Var, Context context) {
        super(context, false);
        this.e = c81Var;
    }

    @Override // jc0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(Math.min(3, ((l66) this.e.d).x) == 0 ? 0 : dp1.h(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
