// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class lbc extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new lbc());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        mbc mbcVar = (mbc) view;
        boolean z2 = false;
        if (gicVar.s) {
            mbcVar.f();
        } else {
            Object obj = gicVar.H;
            if (obj == null) {
                if (gicVar.d == -2) {
                    mbcVar.c();
                } else {
                    mbcVar.d((gicVar.z & 1) != 0, gicVar.r, gicVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z3 = gicVar.J;
                long j = gicVar.y;
                if (z3) {
                    mbcVar.b(j, (TLRPC.TL_forumTopic) obj, gicVar.e);
                } else {
                    mbcVar.g(j, (TLRPC.TL_forumTopic) obj, gicVar.e);
                }
            }
        }
        mbcVar.M = j4e.a(gicVar.z, 8) ? bm.M(10.0f) : 0;
        if (wjcVar != null && wjcVar.l3 && mbcVar.s) {
            z2 = true;
        }
        mbcVar.setReorder(z2);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new mbc(i, yxbVar, context);
    }
}
