// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s49 implements g45, eo9, qo5 {
    public final /* synthetic */ u49 a;

    public /* synthetic */ s49(u49 u49Var) {
        this.a = u49Var;
    }

    @Override // qo5
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.a.i0();
    }

    @Override // eo9
    public final boolean e(int i, View view) {
        u49 u49Var = this.a;
        if (i < u49Var.r || i >= u49Var.s) {
            return false;
        }
        if (!u49Var.H) {
            throw null;
        }
        u49Var.h0(Long.valueOf(u49Var.getMessagesController().C0.keyAt(i - u49Var.r)), view);
        return true;
    }

    @Override // g45
    public final Object k(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(ord.q1(0.12f, ord.v0(null, ord.j7, false)));
        }
        return null;
    }
}
