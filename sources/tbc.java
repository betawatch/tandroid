// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class tbc extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new tbc());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        ubc ubcVar = (ubc) view;
        boolean z2 = false;
        if (kicVar.s) {
            ubcVar.e();
        } else {
            Object obj = kicVar.H;
            if (obj == null) {
                if (kicVar.C == -2) {
                    ubcVar.b(kicVar.r, kicVar.e);
                } else {
                    ubcVar.c((kicVar.z & 1) != 0, kicVar.r, kicVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (kicVar.J) {
                    ubcVar.a(kicVar.y, (TLRPC.TL_forumTopic) obj, kicVar.e);
                } else {
                    ubcVar.f((TLRPC.TL_forumTopic) obj, kicVar.e);
                }
            }
        }
        if (akcVar != null && akcVar.l3 && ubcVar.F) {
            z2 = true;
        }
        ubcVar.setReorder(z2);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new ubc(i, cybVar, context);
    }
}
