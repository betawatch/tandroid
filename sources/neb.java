// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class neb extends xcb {
    public final /* synthetic */ oeb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public neb(oeb oebVar, Context context, cyb cybVar) {
        super(cybVar, context, false);
        this.P = oebVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        seb sebVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(sebVar.E1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(sebVar.E1, TLObject.FLAG_30));
    }
}
