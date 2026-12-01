// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class sq8 extends tb9 {
    public final /* synthetic */ ip8 c;

    public sq8(ip8 ip8Var) {
        this.c = ip8Var;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return false;
    }

    @Override // cc9
    public final int b() {
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        ArrayList arrayList = this.c.f3;
        if (arrayList.isEmpty()) {
            return;
        }
        uq8 uq8Var = (uq8) zc9Var.a;
        uq8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        uq8Var.s = true;
        uq8Var.a(!r2.k3, false, false);
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        uq8 uq8Var = new uq8(this.c, viewGroup.getContext());
        uq8Var.setLayoutParams(new lc9(-1, -2));
        return new eb9(uq8Var);
    }
}
