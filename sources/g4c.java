// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class g4c extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new g4c());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        h4c h4cVar = (h4c) view;
        boolean z2 = false;
        if (ebcVar.s) {
            h4cVar.f();
        } else {
            Object obj = ebcVar.H;
            if (obj == null) {
                if (ebcVar.d == -2) {
                    h4cVar.c();
                } else {
                    h4cVar.d((ebcVar.z & 1) != 0, ebcVar.r, ebcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z3 = ebcVar.J;
                long j = ebcVar.y;
                if (z3) {
                    h4cVar.b(j, (TLRPC.TL_forumTopic) obj, ebcVar.e);
                } else {
                    h4cVar.g(j, (TLRPC.TL_forumTopic) obj, ebcVar.e);
                }
            }
        }
        h4cVar.M = nwd.a(ebcVar.z, 8) ? hm.L(10.0f) : 0;
        if (sccVar != null && sccVar.k3 && h4cVar.s) {
            z2 = true;
        }
        h4cVar.setReorder(z2);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new h4c(i, wqbVar, context);
    }
}
