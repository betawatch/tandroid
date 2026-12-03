// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class gr8 extends kc9 {
    public final /* synthetic */ wp8 c;

    public gr8(wp8 wp8Var) {
        this.c = wp8Var;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return false;
    }

    @Override // rc9
    public final int b() {
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        ArrayList arrayList = this.c.f3;
        if (arrayList.isEmpty()) {
            return;
        }
        ir8 ir8Var = (ir8) od9Var.a;
        ir8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        ir8Var.s = true;
        ir8Var.a(!r2.k3, false, false);
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        ir8 ir8Var = new ir8(this.c, viewGroup.getContext());
        ir8Var.setLayoutParams(new ad9(-1, -2));
        return new vb9(ir8Var);
    }
}
