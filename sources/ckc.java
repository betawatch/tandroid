// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ckc extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new ckc());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        dkc dkcVar = (dkc) view;
        boolean z2 = false;
        if (zqcVar.s) {
            dkcVar.e();
        } else {
            Object obj = zqcVar.H;
            if (obj == null) {
                if (zqcVar.C == -2) {
                    dkcVar.b(zqcVar.r, zqcVar.e);
                } else {
                    dkcVar.c((zqcVar.z & 1) != 0, zqcVar.r, zqcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (zqcVar.J) {
                    dkcVar.a(zqcVar.y, (TLRPC.TL_forumTopic) obj, zqcVar.e);
                } else {
                    dkcVar.f((TLRPC.TL_forumTopic) obj, zqcVar.e);
                }
            }
        }
        if (qscVar != null && qscVar.o3 && dkcVar.I) {
            z2 = true;
        }
        dkcVar.setReorder(z2);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new dkc(i, f6cVar, context);
    }
}
