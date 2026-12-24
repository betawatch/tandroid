// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class eec extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new eec());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        fec fecVar = (fec) view;
        boolean z2 = false;
        if (ykcVar.s) {
            fecVar.f();
        } else {
            Object obj = ykcVar.H;
            if (obj == null) {
                if (ykcVar.d == -2) {
                    fecVar.c();
                } else {
                    fecVar.d((ykcVar.z & 1) != 0, ykcVar.r, ykcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z3 = ykcVar.J;
                long j = ykcVar.y;
                if (z3) {
                    fecVar.b(j, (TLRPC.TL_forumTopic) obj, ykcVar.e);
                } else {
                    fecVar.g(j, (TLRPC.TL_forumTopic) obj, ykcVar.e);
                }
            }
        }
        fecVar.M = q7e.a(ykcVar.z, 8) ? bm.M(10.0f) : 0;
        if (pmcVar != null && pmcVar.k3 && fecVar.s) {
            z2 = true;
        }
        fecVar.setReorder(z2);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new fec(i, k0cVar, context);
    }
}
