// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ls8 implements bx4, kb9, mf5 {
    public final /* synthetic */ os8 a;

    public /* synthetic */ ls8(os8 os8Var) {
        this.a = os8Var;
    }

    @Override // mf5
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.a.a0();
    }

    @Override // kb9
    public final boolean c(int i, View view) {
        os8 os8Var = this.a;
        if (i < os8Var.r || i >= os8Var.s) {
            return false;
        }
        if (!os8Var.E) {
            throw null;
        }
        os8Var.Z(Long.valueOf(os8Var.getMessagesController().x0.keyAt(i - os8Var.r)), view);
        return true;
    }

    @Override // bx4
    public final Object j(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(etb.p1(0.12f, etb.w0(null, etb.p7, false)));
        }
        return null;
    }
}
