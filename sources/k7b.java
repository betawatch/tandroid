// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class k7b extends t5b {
    public final /* synthetic */ l7b P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k7b(l7b l7bVar, Context context, wqb wqbVar) {
        super(wqbVar, context, false);
        this.P = l7bVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        p7b p7bVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(p7bVar.I1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(p7bVar.I1, TLObject.FLAG_30));
    }
}
