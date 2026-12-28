// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hwe extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new hwe());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        iwe iweVar = (iwe) view;
        boolean z2 = false;
        if (d3fVar.s) {
            iweVar.f();
        } else {
            Object obj = d3fVar.H;
            if (obj == null) {
                if (d3fVar.d == -2) {
                    iweVar.c();
                } else {
                    iweVar.d((d3fVar.z & 1) != 0, d3fVar.r, d3fVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z3 = d3fVar.J;
                long j = d3fVar.y;
                if (z3) {
                    iweVar.b(j, (TLRPC.TL_forumTopic) obj, d3fVar.e);
                } else {
                    iweVar.g(j, (TLRPC.TL_forumTopic) obj, d3fVar.e);
                }
            }
        }
        iweVar.P = esg.a(d3fVar.z, 8) ? nm.M(10.0f) : 0;
        if (t4fVar != null && t4fVar.n3 && iweVar.s) {
            z2 = true;
        }
        iweVar.setReorder(z2);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new iwe(i, wieVar, context);
    }
}
