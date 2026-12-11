// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class p9c extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new p9c());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        q9c q9cVar = (q9c) view;
        boolean z2 = false;
        if (ggcVar.s) {
            q9cVar.e();
        } else {
            Object obj = ggcVar.H;
            if (obj == null) {
                if (ggcVar.C == -2) {
                    q9cVar.b(ggcVar.r, ggcVar.e);
                } else {
                    q9cVar.c((ggcVar.z & 1) != 0, ggcVar.r, ggcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (ggcVar.J) {
                    q9cVar.a(ggcVar.y, (TLRPC.TL_forumTopic) obj, ggcVar.e);
                } else {
                    q9cVar.f((TLRPC.TL_forumTopic) obj, ggcVar.e);
                }
            }
        }
        if (whcVar != null && whcVar.l3 && q9cVar.F) {
            z2 = true;
        }
        q9cVar.setReorder(z2);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new q9c(i, ewbVar, context);
    }
}
