// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kw8 implements bz4, qf9, ui5 {
    public final /* synthetic */ nw8 a;

    public /* synthetic */ kw8(nw8 nw8Var) {
        this.a = nw8Var;
    }

    @Override // ui5
    public final void b(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.a.b0();
    }

    @Override // qf9
    public final boolean c(int i, View view) {
        nw8 nw8Var = this.a;
        if (i < nw8Var.r || i >= nw8Var.s) {
            return false;
        }
        if (!nw8Var.E) {
            throw null;
        }
        nw8Var.a0(Long.valueOf(nw8Var.getMessagesController().z0.keyAt(i - nw8Var.r)), view);
        return true;
    }

    @Override // bz4
    public final Object n(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(vxb.p1(0.12f, vxb.v0(null, vxb.j7, false)));
        }
        return null;
    }
}
