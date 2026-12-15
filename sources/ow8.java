// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ow8 implements ez4, uf9, xi5 {
    public final /* synthetic */ rw8 a;

    public /* synthetic */ ow8(rw8 rw8Var) {
        this.a = rw8Var;
    }

    @Override // xi5
    public final void b(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.a.b0();
    }

    @Override // uf9
    public final boolean c(int i, View view) {
        rw8 rw8Var = this.a;
        if (i < rw8Var.r || i >= rw8Var.s) {
            return false;
        }
        if (!rw8Var.E) {
            throw null;
        }
        rw8Var.a0(Long.valueOf(rw8Var.getMessagesController().z0.keyAt(i - rw8Var.r)), view);
        return true;
    }

    @Override // ez4
    public final Object n(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(eyb.p1(0.12f, eyb.v0(null, eyb.j7, false)));
        }
        return null;
    }
}
