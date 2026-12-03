// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class c7c extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new c7c());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        d7c d7cVar = (d7c) view;
        boolean z2 = false;
        if (becVar.s) {
            d7cVar.f();
        } else {
            Object obj = becVar.H;
            if (obj == null) {
                if (becVar.d == -2) {
                    d7cVar.c();
                } else {
                    d7cVar.d((becVar.z & 1) != 0, becVar.r, becVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z3 = becVar.J;
                long j = becVar.y;
                if (z3) {
                    d7cVar.b(j, (TLRPC.TL_forumTopic) obj, becVar.e);
                } else {
                    d7cVar.g(j, (TLRPC.TL_forumTopic) obj, becVar.e);
                }
            }
        }
        d7cVar.M = a0e.a(becVar.z, 8) ? ol.M(10.0f) : 0;
        if (pfcVar != null && pfcVar.k3 && d7cVar.s) {
            z2 = true;
        }
        d7cVar.setReorder(z2);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new d7c(i, rtbVar, context);
    }
}
