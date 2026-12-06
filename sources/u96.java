// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class u96 extends md0 {
    public final /* synthetic */ g91 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u96(g91 g91Var, Context context) {
        super(context, false);
        this.e = g91Var;
    }

    @Override // md0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ul.M(Math.min(3, ((w96) this.e.d).x) == 0 ? 0 : iq1.j(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
