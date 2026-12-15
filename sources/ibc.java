// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ibc extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new ibc());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        jbc jbcVar = (jbc) view;
        boolean z2 = false;
        if (zhcVar.s) {
            jbcVar.e();
        } else {
            Object obj = zhcVar.H;
            if (obj == null) {
                if (zhcVar.C == -2) {
                    jbcVar.b(zhcVar.r, zhcVar.e);
                } else {
                    jbcVar.c((zhcVar.z & 1) != 0, zhcVar.r, zhcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (zhcVar.J) {
                    jbcVar.a(zhcVar.y, (TLRPC.TL_forumTopic) obj, zhcVar.e);
                } else {
                    jbcVar.f((TLRPC.TL_forumTopic) obj, zhcVar.e);
                }
            }
        }
        if (pjcVar != null && pjcVar.l3 && jbcVar.F) {
            z2 = true;
        }
        jbcVar.setReorder(z2);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new jbc(i, rxbVar, context);
    }
}
