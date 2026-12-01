// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ks8 implements cx4, jb9, nf5 {
    public final /* synthetic */ ns8 a;

    public /* synthetic */ ks8(ns8 ns8Var) {
        this.a = ns8Var;
    }

    @Override // nf5
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.a.Z();
    }

    @Override // jb9
    public final boolean c(int i, View view) {
        ns8 ns8Var = this.a;
        if (i < ns8Var.r || i >= ns8Var.s) {
            return false;
        }
        if (!ns8Var.E) {
            throw null;
        }
        ns8Var.Y(Long.valueOf(ns8Var.getMessagesController().x0.keyAt(i - ns8Var.r)), view);
        return true;
    }

    @Override // cx4
    public final Object i(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(ctb.p1(0.12f, ctb.w0(null, ctb.p7, false)));
        }
        return null;
    }
}
