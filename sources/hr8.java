// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hr8 implements fw4, ha9, oe5 {
    public final /* synthetic */ jr8 a;

    public /* synthetic */ hr8(jr8 jr8Var) {
        this.a = jr8Var;
    }

    @Override // oe5
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.a.Z();
    }

    @Override // ha9
    public final boolean d(int i, View view) {
        jr8 jr8Var = this.a;
        if (i < jr8Var.r || i >= jr8Var.s) {
            return false;
        }
        if (!jr8Var.E) {
            throw null;
        }
        jr8Var.Y(Long.valueOf(jr8Var.getMessagesController().x0.keyAt(i - jr8Var.r)), view);
        return true;
    }

    @Override // fw4
    public final Object k(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(xrb.p1(0.12f, xrb.w0(null, xrb.p7, false)));
        }
        return null;
    }
}
