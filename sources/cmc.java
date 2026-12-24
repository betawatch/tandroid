// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cmc extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new cmc());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        dmc dmcVar = (dmc) view;
        boolean z2 = false;
        if (htcVar.s) {
            dmcVar.f();
        } else {
            Object obj = htcVar.H;
            if (obj == null) {
                if (htcVar.d == -2) {
                    dmcVar.c();
                } else {
                    dmcVar.d((htcVar.z & 1) != 0, htcVar.r, htcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z3 = htcVar.J;
                long j = htcVar.y;
                if (z3) {
                    dmcVar.b(j, (TLRPC.TL_forumTopic) obj, htcVar.e);
                } else {
                    dmcVar.g(j, (TLRPC.TL_forumTopic) obj, htcVar.e);
                }
            }
        }
        dmcVar.P = the.a(htcVar.z, 8) ? cn.M(10.0f) : 0;
        if (yucVar != null && yucVar.n3 && dmcVar.s) {
            z2 = true;
        }
        dmcVar.setReorder(z2);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new dmc(i, h8cVar, context);
    }
}
