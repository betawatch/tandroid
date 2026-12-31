// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class f4a extends m5a {
    public final /* synthetic */ View U;
    public final /* synthetic */ nxc V;
    public final /* synthetic */ g4a W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4a(g4a g4aVar, Context context, g5a g5aVar, View view, z4a z4aVar, wue wueVar, View view2, nxc nxcVar) {
        super(g4aVar.e, context, g5aVar, view, z4aVar, wueVar);
        this.W = g4aVar;
        this.U = view2;
        this.V = nxcVar;
    }

    @Override // m5a, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        this.W.e.b1 = null;
    }
}
