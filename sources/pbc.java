// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pbc extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new pbc());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        qbc qbcVar = (qbc) view;
        boolean z2 = false;
        if (kicVar.s) {
            qbcVar.f();
        } else {
            Object obj = kicVar.H;
            if (obj == null) {
                if (kicVar.d == -2) {
                    qbcVar.c();
                } else {
                    qbcVar.d((kicVar.z & 1) != 0, kicVar.r, kicVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z3 = kicVar.J;
                long j = kicVar.y;
                if (z3) {
                    qbcVar.b(j, (TLRPC.TL_forumTopic) obj, kicVar.e);
                } else {
                    qbcVar.g(j, (TLRPC.TL_forumTopic) obj, kicVar.e);
                }
            }
        }
        qbcVar.M = n4e.a(kicVar.z, 8) ? bm.M(10.0f) : 0;
        if (akcVar != null && akcVar.l3 && qbcVar.s) {
            z2 = true;
        }
        qbcVar.setReorder(z2);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new qbc(i, cybVar, context);
    }
}
