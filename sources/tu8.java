// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class tu8 extends zf9 {
    public final /* synthetic */ it8 c;

    public tu8(it8 it8Var) {
        this.c = it8Var;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return false;
    }

    @Override // fg9
    public final int b() {
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        ArrayList arrayList = this.c.g3;
        if (arrayList.isEmpty()) {
            return;
        }
        vu8 vu8Var = (vu8) bh9Var.a;
        vu8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        vu8Var.s = true;
        vu8Var.a(!r2.l3, false, false);
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        vu8 vu8Var = new vu8(this.c, viewGroup.getContext());
        vu8Var.setLayoutParams(new ng9(-1, -2));
        return new kf9(vu8Var);
    }
}
