// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class r9c extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new r9c());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        s9c s9cVar = (s9c) view;
        boolean z2 = false;
        if (sgcVar.s) {
            s9cVar.f();
        } else {
            Object obj = sgcVar.H;
            if (obj == null) {
                if (sgcVar.d == -2) {
                    s9cVar.c();
                } else {
                    s9cVar.d((sgcVar.z & 1) != 0, sgcVar.r, sgcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z3 = sgcVar.J;
                long j = sgcVar.y;
                if (z3) {
                    s9cVar.b(j, (TLRPC.TL_forumTopic) obj, sgcVar.e);
                } else {
                    s9cVar.g(j, (TLRPC.TL_forumTopic) obj, sgcVar.e);
                }
            }
        }
        s9cVar.M = o2e.a(sgcVar.z, 8) ? bm.M(10.0f) : 0;
        if (gicVar != null && gicVar.l3 && s9cVar.s) {
            z2 = true;
        }
        s9cVar.setReorder(z2);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new s9c(i, iwbVar, context);
    }
}
