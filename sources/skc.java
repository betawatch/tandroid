// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class skc extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new skc());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        tkc tkcVar = (tkc) view;
        boolean z2 = false;
        if (yrcVar.s) {
            tkcVar.f();
        } else {
            Object obj = yrcVar.H;
            if (obj == null) {
                if (yrcVar.d == -2) {
                    tkcVar.c();
                } else {
                    tkcVar.d((yrcVar.z & 1) != 0, yrcVar.r, yrcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z3 = yrcVar.J;
                long j = yrcVar.y;
                if (z3) {
                    tkcVar.b(j, (TLRPC.TL_forumTopic) obj, yrcVar.e);
                } else {
                    tkcVar.g(j, (TLRPC.TL_forumTopic) obj, yrcVar.e);
                }
            }
        }
        tkcVar.P = pge.a(yrcVar.z, 8) ? cn.M(10.0f) : 0;
        if (ptcVar != null && ptcVar.n3 && tkcVar.s) {
            z2 = true;
        }
        tkcVar.setReorder(z2);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new tkc(i, z6cVar, context);
    }
}
