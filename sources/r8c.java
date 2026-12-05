// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class r8c extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new r8c());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        s8c s8cVar = (s8c) view;
        boolean z2 = false;
        if (rfcVar.s) {
            s8cVar.f();
        } else {
            Object obj = rfcVar.H;
            if (obj == null) {
                if (rfcVar.d == -2) {
                    s8cVar.c();
                } else {
                    s8cVar.d((rfcVar.z & 1) != 0, rfcVar.r, rfcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z3 = rfcVar.J;
                long j = rfcVar.y;
                if (z3) {
                    s8cVar.b(j, (TLRPC.TL_forumTopic) obj, rfcVar.e);
                } else {
                    s8cVar.g(j, (TLRPC.TL_forumTopic) obj, rfcVar.e);
                }
            }
        }
        s8cVar.M = q1e.a(rfcVar.z, 8) ? pl.M(10.0f) : 0;
        if (fhcVar != null && fhcVar.k3 && s8cVar.s) {
            z2 = true;
        }
        s8cVar.setReorder(z2);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new s8c(i, hvbVar, context);
    }
}
