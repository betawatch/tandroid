// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class g7c extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new g7c());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        h7c h7cVar = (h7c) view;
        boolean z2 = false;
        if (becVar.s) {
            h7cVar.e();
        } else {
            Object obj = becVar.H;
            if (obj == null) {
                if (becVar.C == -2) {
                    h7cVar.b(becVar.r, becVar.e);
                } else {
                    h7cVar.c((becVar.z & 1) != 0, becVar.r, becVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (becVar.J) {
                    h7cVar.a(becVar.y, (TLRPC.TL_forumTopic) obj, becVar.e);
                } else {
                    h7cVar.f((TLRPC.TL_forumTopic) obj, becVar.e);
                }
            }
        }
        if (pfcVar != null && pfcVar.k3 && h7cVar.F) {
            z2 = true;
        }
        h7cVar.setReorder(z2);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new h7c(i, rtbVar, context);
    }
}
