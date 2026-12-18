// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j39 implements h35, rm9, sn5 {
    public final /* synthetic */ m39 a;

    public /* synthetic */ j39(m39 m39Var) {
        this.a = m39Var;
    }

    @Override // sn5
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.a.h0();
    }

    @Override // rm9
    public final boolean d(int i, View view) {
        m39 m39Var = this.a;
        if (i < m39Var.r || i >= m39Var.s) {
            return false;
        }
        if (!m39Var.H) {
            throw null;
        }
        m39Var.g0(Long.valueOf(m39Var.getMessagesController().C0.keyAt(i - m39Var.r)), view);
        return true;
    }

    @Override // h35
    public final Object m(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(j6c.p1(0.12f, j6c.v0(null, j6c.j7, false)));
        }
        return null;
    }
}
