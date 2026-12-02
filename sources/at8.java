// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class at8 implements wx4, cc9, hg5 {
    public final /* synthetic */ dt8 a;

    public /* synthetic */ at8(dt8 dt8Var) {
        this.a = dt8Var;
    }

    @Override // hg5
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
        dt8Var.Z(Long.valueOf(dt8Var.getMessagesController().x0.keyAt(i - dt8Var.r)), view);
        return true;
    }

    @Override // wx4
    public final Object j(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(xtb.p1(0.12f, xtb.w0(null, xtb.p7, false)));
        }
        return null;
    }
}
