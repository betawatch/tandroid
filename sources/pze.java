// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pze extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new pze());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        qze qzeVar = (qze) view;
        boolean z2 = false;
        if (v6fVar.s) {
            qzeVar.e();
        } else {
            Object obj = v6fVar.H;
            if (obj == null) {
                if (v6fVar.C == -2) {
                    qzeVar.b(v6fVar.r, v6fVar.e);
                } else {
                    qzeVar.c((v6fVar.z & 1) != 0, v6fVar.r, v6fVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (v6fVar.J) {
                    qzeVar.a(v6fVar.y, (TLRPC.TL_forumTopic) obj, v6fVar.e);
                } else {
                    qzeVar.f((TLRPC.TL_forumTopic) obj, v6fVar.e);
                }
            }
        }
        if (l8fVar != null && l8fVar.n3 && qzeVar.I) {
            z2 = true;
        }
        qzeVar.setReorder(z2);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new qze(i, uleVar, context);
    }
}
