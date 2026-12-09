// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class du8 extends gf9 {
    public final /* synthetic */ ss8 c;

    public du8(ss8 ss8Var) {
        this.c = ss8Var;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return false;
    }

    @Override // mf9
    public final int b() {
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        ArrayList arrayList = this.c.g3;
        if (arrayList.isEmpty()) {
            return;
        }
        fu8 fu8Var = (fu8) ig9Var.a;
        fu8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        fu8Var.s = true;
        fu8Var.a(!r2.l3, false, false);
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        fu8 fu8Var = new fu8(this.c, viewGroup.getContext());
        fu8Var.setLayoutParams(new uf9(-1, -2));
        return new re9(fu8Var);
    }
}
