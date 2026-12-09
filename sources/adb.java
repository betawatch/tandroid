// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class adb extends ibb {
    public final /* synthetic */ bdb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public adb(bdb bdbVar, Context context, iwb iwbVar) {
        super(iwbVar, context, false);
        this.P = bdbVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        fdb fdbVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(fdbVar.E1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(fdbVar.E1, TLObject.FLAG_30));
    }
}
