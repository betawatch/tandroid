// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gy8 implements kz4, rh9, kj5 {
    public final /* synthetic */ iy8 a;

    public /* synthetic */ gy8(iy8 iy8Var) {
        this.a = iy8Var;
    }

    @Override // kj5
    public final void b(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.a.a0();
    }

    @Override // rh9
    public final boolean e(int i, View view) {
        iy8 iy8Var = this.a;
        if (i < iy8Var.r || i >= iy8Var.s) {
            return false;
        }
        if (!iy8Var.E) {
            throw null;
        }
        iy8Var.Z(Long.valueOf(iy8Var.getMessagesController().z0.keyAt(i - iy8Var.r)), view);
        return true;
    }

    @Override // kz4
    public final Object k(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(p0c.p1(0.12f, p0c.v0(null, p0c.j7, false)));
        }
        return null;
    }
}
