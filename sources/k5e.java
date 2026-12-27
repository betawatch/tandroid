// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class k5e extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new k5e());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        l5e l5eVar = (l5e) view;
        boolean z2 = false;
        if (lceVar.s) {
            l5eVar.e();
        } else {
            Object obj = lceVar.H;
            if (obj == null) {
                if (lceVar.C == -2) {
                    l5eVar.b(lceVar.r, lceVar.e);
                } else {
                    l5eVar.c((lceVar.z & 1) != 0, lceVar.r, lceVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (lceVar.J) {
                    l5eVar.a(lceVar.y, (TLRPC.TL_forumTopic) obj, lceVar.e);
                } else {
                    l5eVar.f((TLRPC.TL_forumTopic) obj, lceVar.e);
                }
            }
        }
        if (ceeVar != null && ceeVar.n3 && l5eVar.I) {
            z2 = true;
        }
        l5eVar.setReorder(z2);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new l5e(i, krdVar, context);
    }
}
