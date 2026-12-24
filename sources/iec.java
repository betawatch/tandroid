// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class iec extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new iec());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        jec jecVar = (jec) view;
        boolean z2 = false;
        if (ykcVar.s) {
            jecVar.e();
        } else {
            Object obj = ykcVar.H;
            if (obj == null) {
                if (ykcVar.C == -2) {
                    jecVar.b(ykcVar.r, ykcVar.e);
                } else {
                    jecVar.c((ykcVar.z & 1) != 0, ykcVar.r, ykcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (ykcVar.J) {
                    jecVar.a(ykcVar.y, (TLRPC.TL_forumTopic) obj, ykcVar.e);
                } else {
                    jecVar.f((TLRPC.TL_forumTopic) obj, ykcVar.e);
                }
            }
        }
        if (pmcVar != null && pmcVar.k3 && jecVar.F) {
            z2 = true;
        }
        jecVar.setReorder(z2);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new jec(i, k0cVar, context);
    }
}
