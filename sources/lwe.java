// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lwe extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new lwe());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        mwe mweVar = (mwe) view;
        boolean z2 = false;
        if (d3fVar.s) {
            mweVar.e();
        } else {
            Object obj = d3fVar.H;
            if (obj == null) {
                if (d3fVar.C == -2) {
                    mweVar.b(d3fVar.r, d3fVar.e);
                } else {
                    mweVar.c((d3fVar.z & 1) != 0, d3fVar.r, d3fVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (d3fVar.J) {
                    mweVar.a(d3fVar.y, (TLRPC.TL_forumTopic) obj, d3fVar.e);
                } else {
                    mweVar.f((TLRPC.TL_forumTopic) obj, d3fVar.e);
                }
            }
        }
        if (t4fVar != null && t4fVar.n3 && mweVar.I) {
            z2 = true;
        }
        mweVar.setReorder(z2);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new mwe(i, wieVar, context);
    }
}
