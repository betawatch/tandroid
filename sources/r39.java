// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r39 implements f45, fn9, oo5 {
    public final /* synthetic */ v39 a;

    public /* synthetic */ r39(v39 v39Var) {
        this.a = v39Var;
    }

    @Override // oo5
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.a.i0();
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        v39 v39Var = this.a;
        if (i < v39Var.r || i >= v39Var.s) {
            return false;
        }
        if (!v39Var.H) {
            throw null;
        }
        v39Var.h0(Long.valueOf(v39Var.getMessagesController().C0.keyAt(i - v39Var.r)), view);
        return true;
    }

    @Override // f45
    public final Object k(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(fqd.q1(0.12f, fqd.v0(null, fqd.j7, false)));
        }
        return null;
    }
}
