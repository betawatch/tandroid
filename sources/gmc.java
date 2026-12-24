// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gmc extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new gmc());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        hmc hmcVar = (hmc) view;
        boolean z2 = false;
        if (htcVar.s) {
            hmcVar.e();
        } else {
            Object obj = htcVar.H;
            if (obj == null) {
                if (htcVar.C == -2) {
                    hmcVar.b(htcVar.r, htcVar.e);
                } else {
                    hmcVar.c((htcVar.z & 1) != 0, htcVar.r, htcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (htcVar.J) {
                    hmcVar.a(htcVar.y, (TLRPC.TL_forumTopic) obj, htcVar.e);
                } else {
                    hmcVar.f((TLRPC.TL_forumTopic) obj, htcVar.e);
                }
            }
        }
        if (yucVar != null && yucVar.n3 && hmcVar.I) {
            z2 = true;
        }
        hmcVar.setReorder(z2);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new hmc(i, h8cVar, context);
    }
}
