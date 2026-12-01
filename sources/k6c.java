// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class k6c extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new k6c());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        l6c l6cVar = (l6c) view;
        boolean z2 = false;
        if (hdcVar.s) {
            l6cVar.f();
        } else {
            Object obj = hdcVar.H;
            if (obj == null) {
                if (hdcVar.d == -2) {
                    l6cVar.c();
                } else {
                    l6cVar.d((hdcVar.z & 1) != 0, hdcVar.r, hdcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z3 = hdcVar.J;
                long j = hdcVar.y;
                if (z3) {
                    l6cVar.b(j, (TLRPC.TL_forumTopic) obj, hdcVar.e);
                } else {
                    l6cVar.g(j, (TLRPC.TL_forumTopic) obj, hdcVar.e);
                }
            }
        }
        l6cVar.M = bzd.a(hdcVar.z, 8) ? gl.M(10.0f) : 0;
        if (vecVar != null && vecVar.k3 && l6cVar.s) {
            z2 = true;
        }
        l6cVar.setReorder(z2);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new l6c(i, atbVar, context);
    }
}
