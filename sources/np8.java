// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class np8 extends qa9 {
    public final /* synthetic */ co8 c;

    public np8(co8 co8Var) {
        this.c = co8Var;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return false;
    }

    @Override // xa9
    public final int b() {
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        ArrayList arrayList = this.c.f3;
        if (arrayList.isEmpty()) {
            return;
        }
        pp8 pp8Var = (pp8) ub9Var.a;
        pp8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        pp8Var.s = true;
        pp8Var.a(!r2.k3, false, false);
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        pp8 pp8Var = new pp8(this.c, viewGroup.getContext());
        pp8Var.setLayoutParams(new gb9(-1, -2));
        return new ba9(pp8Var);
    }
}
