// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class a39 extends no9 {
    public final /* synthetic */ q19 c;

    public a39(q19 q19Var) {
        this.c = q19Var;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return false;
    }

    @Override // to9
    public final int b() {
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        ArrayList arrayList = this.c.i3;
        if (arrayList.isEmpty()) {
            return;
        }
        c39 c39Var = (c39) pp9Var.a;
        c39Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        c39Var.s = true;
        c39Var.a(!r2.n3, false, false);
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        c39 c39Var = new c39(this.c, viewGroup.getContext());
        c39Var.setLayoutParams(new bp9(-1, -2));
        return new yn9(c39Var);
    }
}
