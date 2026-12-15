// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nw8 implements dz4, tf9, wi5 {
    public final /* synthetic */ qw8 a;

    public /* synthetic */ nw8(qw8 qw8Var) {
        this.a = qw8Var;
    }

    @Override // wi5
    public final void b(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.a.b0();
    }

    @Override // tf9
    public final boolean c(int i, View view) {
        qw8 qw8Var = this.a;
        if (i < qw8Var.r || i >= qw8Var.s) {
            return false;
        }
        if (!qw8Var.E) {
            throw null;
        }
        qw8Var.a0(Long.valueOf(qw8Var.getMessagesController().z0.keyAt(i - qw8Var.r)), view);
        return true;
    }

    @Override // dz4
    public final Object n(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(cyb.p1(0.12f, cyb.v0(null, cyb.j7, false)));
        }
        return null;
    }
}
