// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ni6 extends df0 {
    public final /* synthetic */ fb1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni6(fb1 fb1Var, Context context) {
        super(context, false);
        this.e = fb1Var;
    }

    @Override // df0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(Math.min(3, ((pi6) this.e.d).x) == 0 ? 0 : ds1.i(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
