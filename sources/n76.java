// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class n76 extends jc0 {
    public final /* synthetic */ c81 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n76(c81 c81Var, Context context) {
        super(context, false);
        this.e = c81Var;
    }

    @Override // jc0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(hl.M(Math.min(3, ((p76) this.e.d).x) == 0 ? 0 : dp1.h(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
