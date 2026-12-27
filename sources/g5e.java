// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g5e extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new g5e());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        h5e h5eVar = (h5e) view;
        boolean z2 = false;
        if (lceVar.s) {
            h5eVar.f();
        } else {
            Object obj = lceVar.H;
            if (obj == null) {
                if (lceVar.d == -2) {
                    h5eVar.c();
                } else {
                    h5eVar.d((lceVar.z & 1) != 0, lceVar.r, lceVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z3 = lceVar.J;
                long j = lceVar.y;
                if (z3) {
                    h5eVar.b(j, (TLRPC.TL_forumTopic) obj, lceVar.e);
                } else {
                    h5eVar.g(j, (TLRPC.TL_forumTopic) obj, lceVar.e);
                }
            }
        }
        h5eVar.P = e1g.a(lceVar.z, 8) ? an.M(10.0f) : 0;
        if (ceeVar != null && ceeVar.n3 && h5eVar.s) {
            z2 = true;
        }
        h5eVar.setReorder(z2);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new h5e(i, krdVar, context);
    }
}
