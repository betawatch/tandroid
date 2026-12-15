// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ebc extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new ebc());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        fbc fbcVar = (fbc) view;
        boolean z2 = false;
        if (zhcVar.s) {
            fbcVar.f();
        } else {
            Object obj = zhcVar.H;
            if (obj == null) {
                if (zhcVar.d == -2) {
                    fbcVar.c();
                } else {
                    fbcVar.d((zhcVar.z & 1) != 0, zhcVar.r, zhcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z3 = zhcVar.J;
                long j = zhcVar.y;
                if (z3) {
                    fbcVar.b(j, (TLRPC.TL_forumTopic) obj, zhcVar.e);
                } else {
                    fbcVar.g(j, (TLRPC.TL_forumTopic) obj, zhcVar.e);
                }
            }
        }
        fbcVar.M = z3e.a(zhcVar.z, 8) ? bm.M(10.0f) : 0;
        if (pjcVar != null && pjcVar.l3 && fbcVar.s) {
            z2 = true;
        }
        fbcVar.setReorder(z2);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new fbc(i, rxbVar, context);
    }
}
