// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pab extends dbc {
    public static final /* synthetic */ int c = 0;
    public je4 b;

    static {
        dbc.h(new pab());
    }

    @Override // dbc
    public final void a(u99 u99Var, View view, ebc ebcVar) {
        ((dma) view).l(ebcVar != null && ebcVar.h, false);
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        dma dmaVar = (dma) view;
        dmaVar.k(ebcVar.w, (s67) ebcVar.H, false);
        dmaVar.i(ebcVar.e, false);
        dmaVar.l(ebcVar.h, false);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        if (this.b == null) {
            this.b = new je4(context, wqbVar);
        }
        dma dmaVar = new dma(context, this.b, i);
        dmaVar.x0 = true;
        dmaVar.e0 = true;
        return dmaVar;
    }

    @Override // dbc
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        return ebcVar.r == ebcVar2.r && ebcVar.e == ebcVar2.e && ebcVar.C == ebcVar2.C;
    }
}
