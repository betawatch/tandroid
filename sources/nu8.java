// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nu8 extends jf9 {
    public final /* synthetic */ ft8 c;

    public nu8(ft8 ft8Var) {
        this.c = ft8Var;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return false;
    }

    @Override // of9
    public final int b() {
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        ArrayList arrayList = this.c.i3;
        if (arrayList.isEmpty()) {
            return;
        }
        pu8 pu8Var = (pu8) kg9Var.a;
        pu8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        pu8Var.s = true;
        pu8Var.a(!r2.n3, false, false);
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        pu8 pu8Var = new pu8(this.c, viewGroup.getContext());
        pu8Var.setLayoutParams(new wf9(-1, -2));
        return new ue9(pu8Var);
    }
}
