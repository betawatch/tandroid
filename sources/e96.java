// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class e96 extends gd0 {
    public final /* synthetic */ a91 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e96(a91 a91Var, Context context) {
        super(context, false);
        this.e = a91Var;
    }

    @Override // gd0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(Math.min(3, ((g96) this.e.d).x) == 0 ? 0 : cq1.h(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
