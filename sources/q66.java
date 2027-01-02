// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class q66 extends ce0 {
    public final /* synthetic */ a10 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q66(a10 a10Var, Context context) {
        super(context, false);
        this.e = a10Var;
    }

    @Override // ce0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(Math.min(3, ((s66) this.e.d).x) == 0 ? 0 : op1.i(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
