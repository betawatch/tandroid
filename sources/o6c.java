// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class o6c extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new o6c());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        p6c p6cVar = (p6c) view;
        boolean z2 = false;
        if (hdcVar.s) {
            p6cVar.e();
        } else {
            Object obj = hdcVar.H;
            if (obj == null) {
                if (hdcVar.C == -2) {
                    p6cVar.b(hdcVar.r, hdcVar.e);
                } else {
                    p6cVar.c((hdcVar.z & 1) != 0, hdcVar.r, hdcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (hdcVar.J) {
                    p6cVar.a(hdcVar.y, (TLRPC.TL_forumTopic) obj, hdcVar.e);
                } else {
                    p6cVar.f((TLRPC.TL_forumTopic) obj, hdcVar.e);
                }
            }
        }
        if (vecVar != null && vecVar.k3 && p6cVar.F) {
            z2 = true;
        }
        p6cVar.setReorder(z2);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new p6c(i, atbVar, context);
    }
}
