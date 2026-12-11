// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class l9c extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new l9c());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        m9c m9cVar = (m9c) view;
        boolean z2 = false;
        if (ggcVar.s) {
            m9cVar.f();
        } else {
            Object obj = ggcVar.H;
            if (obj == null) {
                if (ggcVar.d == -2) {
                    m9cVar.c();
                } else {
                    m9cVar.d((ggcVar.z & 1) != 0, ggcVar.r, ggcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z3 = ggcVar.J;
                long j = ggcVar.y;
                if (z3) {
                    m9cVar.b(j, (TLRPC.TL_forumTopic) obj, ggcVar.e);
                } else {
                    m9cVar.g(j, (TLRPC.TL_forumTopic) obj, ggcVar.e);
                }
            }
        }
        m9cVar.M = h2e.a(ggcVar.z, 8) ? am.M(10.0f) : 0;
        if (whcVar != null && whcVar.l3 && m9cVar.s) {
            z2 = true;
        }
        m9cVar.setReorder(z2);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new m9c(i, ewbVar, context);
    }
}
