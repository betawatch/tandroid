// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class no8 extends t99 {
    public final /* synthetic */ dn8 c;

    public no8(dn8 dn8Var) {
        this.c = dn8Var;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    @Override // aa9
    public final int b() {
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        ArrayList arrayList = this.c.f3;
        if (arrayList.isEmpty()) {
            return;
        }
        po8 po8Var = (po8) xa9Var.a;
        po8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        po8Var.s = true;
        po8Var.a(!r2.k3, false, false);
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        po8 po8Var = new po8(this.c, viewGroup.getContext());
        po8Var.setLayoutParams(new ja9(-1, -2));
        return new e99(po8Var);
    }
}
