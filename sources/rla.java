// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class rla extends oz8 {
    public final /* synthetic */ uoa W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rla(uoa uoaVar, e eVar, Context context, int i, long j, stb stbVar, im0 im0Var) {
        super(eVar, context, i, j, stbVar, im0Var);
        this.W = uoaVar;
    }

    @Override // oz8
    public final void q(boolean z) {
        uoa uoaVar = this.W;
        TextView textView = uoaVar.t0;
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new r88((byte) 13, (Object) this, z)).start();
        uoaVar.G1(true);
        uoaVar.Q0();
    }
}
