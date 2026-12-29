// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lze extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new lze());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        mze mzeVar = (mze) view;
        boolean z2 = false;
        if (v6fVar.s) {
            mzeVar.f();
        } else {
            Object obj = v6fVar.H;
            if (obj == null) {
                if (v6fVar.d == -2) {
                    mzeVar.c();
                } else {
                    mzeVar.d((v6fVar.z & 1) != 0, v6fVar.r, v6fVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z3 = v6fVar.J;
                long j = v6fVar.y;
                if (z3) {
                    mzeVar.b(j, (TLRPC.TL_forumTopic) obj, v6fVar.e);
                } else {
                    mzeVar.g(j, (TLRPC.TL_forumTopic) obj, v6fVar.e);
                }
            }
        }
        mzeVar.P = uvg.a(v6fVar.z, 8) ? nm.M(10.0f) : 0;
        if (l8fVar != null && l8fVar.n3 && mzeVar.s) {
            z2 = true;
        }
        mzeVar.setReorder(z2);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new mze(i, uleVar, context);
    }
}
