// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bla extends wy8 {
    public final /* synthetic */ eoa W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bla(eoa eoaVar, e eVar, Context context, int i, long j, ysb ysbVar, wl0 wl0Var) {
        super(eVar, context, i, j, ysbVar, wl0Var);
        this.W = eoaVar;
    }

    @Override // wy8
    public final void q(boolean z) {
        eoa eoaVar = this.W;
        TextView textView = eoaVar.t0;
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new a88((byte) 13, (Object) this, z)).start();
        eoaVar.G1(true);
        eoaVar.Q0();
    }
}
