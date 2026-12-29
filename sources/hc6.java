// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hc6 extends ie0 {
    public final /* synthetic */ v91 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc6(v91 v91Var, Context context) {
        super(context, false);
        this.e = v91Var;
    }

    @Override // ie0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(Math.min(3, ((jc6) this.e.d).x) == 0 ? 0 : oq1.i(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
