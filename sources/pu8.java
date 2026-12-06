// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class pu8 implements ly4, sd9, vg5 {
    public final /* synthetic */ su8 a;

    public /* synthetic */ pu8(su8 su8Var) {
        this.a = su8Var;
    }

    @Override // vg5
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.a.a0();
    }

    @Override // sd9
    public final boolean d(int i, View view) {
        su8 su8Var = this.a;
        if (i < su8Var.r || i >= su8Var.s) {
            return false;
        }
        if (!su8Var.E) {
            throw null;
        }
        su8Var.Z(Long.valueOf(su8Var.getMessagesController().z0.keyAt(i - su8Var.r)), view);
        return true;
    }

    @Override // ly4
    public final Object l(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(svb.r1(0.12f, svb.x0(null, svb.p7, false)));
        }
        return null;
    }
}
