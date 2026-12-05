// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ubb extends eab {
    public final /* synthetic */ vbb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ubb(vbb vbbVar, Context context, hvb hvbVar) {
        super(hvbVar, context, false);
        this.P = vbbVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        zbb zbbVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(zbbVar.E1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(zbbVar.E1, TLObject.FLAG_30));
    }
}
