// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class pia extends kw8 {
    public final /* synthetic */ sla W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pia(sla slaVar, e eVar, Context context, int i, long j, kqb kqbVar, ll0 ll0Var) {
        super(eVar, context, i, j, kqbVar, ll0Var);
        this.W = slaVar;
    }

    @Override // kw8
    public final void q(boolean z) {
        sla slaVar = this.W;
        TextView textView = slaVar.t0;
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new q58((byte) 13, (Object) this, z)).start();
        slaVar.G1(true);
        slaVar.Q0();
    }
}
