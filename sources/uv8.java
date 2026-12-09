// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uv8 implements py4, xe9, zh5 {
    public final /* synthetic */ xv8 a;

    public /* synthetic */ uv8(xv8 xv8Var) {
        this.a = xv8Var;
    }

    @Override // zh5
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.a.a0();
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        xv8 xv8Var = this.a;
        if (i < xv8Var.r || i >= xv8Var.s) {
            return false;
        }
        if (!xv8Var.E) {
            throw null;
        }
        xv8Var.Z(Long.valueOf(xv8Var.getMessagesController().z0.keyAt(i - xv8Var.r)), view);
        return true;
    }

    @Override // py4
    public final Object h(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(nwb.r1(0.12f, nwb.x0(null, nwb.p7, false)));
        }
        return null;
    }
}
