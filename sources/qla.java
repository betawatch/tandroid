// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qla extends nz8 {
    public final /* synthetic */ toa W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qla(toa toaVar, e eVar, Context context, int i, long j, rtb rtbVar, im0 im0Var) {
        super(eVar, context, i, j, rtbVar, im0Var);
        this.W = toaVar;
    }

    @Override // nz8
    public final void q(boolean z) {
        toa toaVar = this.W;
        TextView textView = toaVar.t0;
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new q88((byte) 13, (Object) this, z)).start();
        toaVar.G1(true);
        toaVar.Q0();
    }
}
