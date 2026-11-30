// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class a4c extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new a4c());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        b4c b4cVar = (b4c) view;
        boolean z2 = false;
        if (tacVar.s) {
            b4cVar.e();
        } else {
            Object obj = tacVar.H;
            if (obj == null) {
                if (tacVar.C == -2) {
                    b4cVar.b(tacVar.r, tacVar.e);
                } else {
                    b4cVar.c((tacVar.z & 1) != 0, tacVar.r, tacVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (tacVar.J) {
                    b4cVar.a(tacVar.y, (TLRPC.TL_forumTopic) obj, tacVar.e);
                } else {
                    b4cVar.f((TLRPC.TL_forumTopic) obj, tacVar.e);
                }
            }
        }
        if (hccVar != null && hccVar.k3 && b4cVar.F) {
            z2 = true;
        }
        b4cVar.setReorder(z2);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new b4c(i, kqbVar, context);
    }
}
