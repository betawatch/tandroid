// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dcb extends nab {
    public final /* synthetic */ ecb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dcb(ecb ecbVar, Context context, nvb nvbVar) {
        super(nvbVar, context, false);
        this.P = ecbVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        icb icbVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(icbVar.E1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(icbVar.E1, TLObject.FLAG_30));
    }
}
