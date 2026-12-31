// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class u86 extends de0 {
    public final /* synthetic */ b10 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u86(b10 b10Var, Context context) {
        super(context, false);
        this.e = b10Var;
    }

    @Override // de0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(Math.min(3, ((w86) this.e.d).x) == 0 ? 0 : vp1.i(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
