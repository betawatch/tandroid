// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gq8 implements fw4, k99, ge5 {
    public final /* synthetic */ iq8 a;

    public /* synthetic */ gq8(iq8 iq8Var) {
        this.a = iq8Var;
    }

    @Override // ge5
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.a.a0();
    }

    @Override // k99
    public final boolean d(int i, View view) {
        iq8 iq8Var = this.a;
        if (i < iq8Var.r || i >= iq8Var.s) {
            return false;
        }
        if (!iq8Var.E) {
            throw null;
        }
        iq8Var.Z(Long.valueOf(iq8Var.getMessagesController().x0.keyAt(i - iq8Var.r)), view);
        return true;
    }

    @Override // fw4
    public final Object j(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(brb.p1(0.12f, brb.w0(null, brb.p7, false)));
        }
        return null;
    }
}
