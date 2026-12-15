// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class keb extends ucb {
    public final /* synthetic */ leb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public keb(leb lebVar, Context context, yxb yxbVar) {
        super(yxbVar, context, false);
        this.P = lebVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        peb pebVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pebVar.E1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pebVar.E1, TLObject.FLAG_30));
    }
}
