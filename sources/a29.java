// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a29 extends on9 {
    public final /* synthetic */ q09 c;

    public a29(q09 q09Var) {
        this.c = q09Var;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return false;
    }

    @Override // un9
    public final int b() {
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        ArrayList arrayList = this.c.i3;
        if (arrayList.isEmpty()) {
            return;
        }
        c29 c29Var = (c29) qo9Var.a;
        c29Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        c29Var.s = true;
        c29Var.a(!r2.n3, false, false);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        c29 c29Var = new c29(this.c, viewGroup.getContext());
        c29Var.setLayoutParams(new co9(-1, -2));
        return new zm9(c29Var);
    }
}
