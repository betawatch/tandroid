// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gmb extends pkb {
    public final /* synthetic */ hmb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gmb(hmb hmbVar, Context context, f6c f6cVar) {
        super(f6cVar, context, false);
        this.S = hmbVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        lmb lmbVar = this.S.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(lmbVar.H1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(lmbVar.H1, TLObject.FLAG_30));
    }
}
