// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class n3a extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new n3a());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ((p3a) view).d((jn0) lceVar.H, (m3a) lceVar.I, lceVar.s);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        p3a p3aVar = new p3a(context, krdVar);
        p3aVar.setBackground(new by9(ord.u0(ord.X5, krdVar)));
        return p3aVar;
    }

    @Override // kce
    public final boolean f() {
        return false;
    }
}
