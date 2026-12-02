// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class p9b extends y7b {
    public final /* synthetic */ q9b P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p9b(q9b q9bVar, Context context, atb atbVar) {
        super(atbVar, context, false);
        this.P = q9bVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        u9b u9bVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(u9bVar.E1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(u9bVar.E1, TLObject.FLAG_30));
    }
}
