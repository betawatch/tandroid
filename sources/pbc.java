// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pbc extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new pbc());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        qbc qbcVar = (qbc) view;
        boolean z2 = false;
        if (gicVar.s) {
            qbcVar.e();
        } else {
            Object obj = gicVar.H;
            if (obj == null) {
                if (gicVar.C == -2) {
                    qbcVar.b(gicVar.r, gicVar.e);
                } else {
                    qbcVar.c((gicVar.z & 1) != 0, gicVar.r, gicVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (gicVar.J) {
                    qbcVar.a(gicVar.y, (TLRPC.TL_forumTopic) obj, gicVar.e);
                } else {
                    qbcVar.f((TLRPC.TL_forumTopic) obj, gicVar.e);
                }
            }
        }
        if (wjcVar != null && wjcVar.l3 && qbcVar.F) {
            z2 = true;
        }
        qbcVar.setReorder(z2);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new qbc(i, yxbVar, context);
    }
}
