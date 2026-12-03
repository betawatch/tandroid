// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class at8 implements xx4, cc9, ig5 {
    public final /* synthetic */ dt8 a;

    public /* synthetic */ at8(dt8 dt8Var) {
        this.a = dt8Var;
    }

    @Override // ig5
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.a.a0();
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        dt8 dt8Var = this.a;
        if (i < dt8Var.r || i >= dt8Var.s) {
            return false;
        }
        if (!dt8Var.E) {
            throw null;
        }
        dt8Var.Z(Long.valueOf(dt8Var.getMessagesController().z0.keyAt(i - dt8Var.r)), view);
        return true;
    }

    @Override // xx4
    public final Object j(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(wtb.p1(0.12f, wtb.w0(null, wtb.p7, false)));
        }
        return null;
    }
}
