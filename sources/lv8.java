// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lv8 implements ny4, oe9, zh5 {
    public final /* synthetic */ ov8 a;

    public /* synthetic */ lv8(ov8 ov8Var) {
        this.a = ov8Var;
    }

    @Override // zh5
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.a.b0();
    }

    @Override // oe9
    public final boolean d(int i, View view) {
        ov8 ov8Var = this.a;
        if (i < ov8Var.r || i >= ov8Var.s) {
            return false;
        }
        if (!ov8Var.E) {
            throw null;
        }
        ov8Var.a0(Long.valueOf(ov8Var.getMessagesController().z0.keyAt(i - ov8Var.r)), view);
        return true;
    }

    @Override // ny4
    public final Object j(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(jwb.r1(0.12f, jwb.x0(null, jwb.p7, false)));
        }
        return null;
    }
}
