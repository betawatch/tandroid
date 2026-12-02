// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class cla extends xy8 {
    public final /* synthetic */ foa W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cla(foa foaVar, e eVar, Context context, int i, long j, atb atbVar, wl0 wl0Var) {
        super(eVar, context, i, j, atbVar, wl0Var);
        this.W = foaVar;
    }

    @Override // xy8
    public final void q(boolean z) {
        foa foaVar = this.W;
        TextView textView = foaVar.t0;
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new b88((byte) 13, (Object) this, z)).start();
        foaVar.G1(true);
        foaVar.Q0();
    }
}
