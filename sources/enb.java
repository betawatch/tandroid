// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class enb extends nlb {
    public final /* synthetic */ fnb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public enb(fnb fnbVar, Context context, z6c z6cVar) {
        super(z6cVar, context, false);
        this.S = fnbVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        jnb jnbVar = this.S.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(jnbVar.H1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(jnbVar.H1, TLObject.FLAG_30));
    }
}
