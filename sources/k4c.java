// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class k4c extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new k4c());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        l4c l4cVar = (l4c) view;
        boolean z2 = false;
        if (ebcVar.s) {
            l4cVar.e();
        } else {
            Object obj = ebcVar.H;
            if (obj == null) {
                if (ebcVar.C == -2) {
                    l4cVar.b(ebcVar.r, ebcVar.e);
                } else {
                    l4cVar.c((ebcVar.z & 1) != 0, ebcVar.r, ebcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (ebcVar.J) {
                    l4cVar.a(ebcVar.y, (TLRPC.TL_forumTopic) obj, ebcVar.e);
                } else {
                    l4cVar.f((TLRPC.TL_forumTopic) obj, ebcVar.e);
                }
            }
        }
        if (sccVar != null && sccVar.k3 && l4cVar.F) {
            z2 = true;
        }
        l4cVar.setReorder(z2);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new l4c(i, wqbVar, context);
    }
}
