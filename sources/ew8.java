// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ew8 implements f05, af9, ej5 {
    public final /* synthetic */ gw8 a;

    public /* synthetic */ ew8(gw8 gw8Var) {
        this.a = gw8Var;
    }

    @Override // ej5
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.a.i0();
    }

    @Override // af9
    public final boolean f(int i, View view) {
        gw8 gw8Var = this.a;
        if (i < gw8Var.r || i >= gw8Var.s) {
            return false;
        }
        if (!gw8Var.H) {
            throw null;
        }
        gw8Var.h0(Long.valueOf(gw8Var.getMessagesController().C0.keyAt(i - gw8Var.r)), view);
        return true;
    }

    @Override // f05
    public final Object k(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(aje.q1(0.12f, aje.v0(null, aje.j7, false)));
        }
        return null;
    }
}
