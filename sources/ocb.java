// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ocb extends xab {
    public final /* synthetic */ pcb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ocb(pcb pcbVar, Context context, wie wieVar) {
        super(wieVar, context, false);
        this.S = pcbVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        tcb tcbVar = this.S.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(tcbVar.H1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(tcbVar.H1, TLObject.FLAG_30));
    }
}
