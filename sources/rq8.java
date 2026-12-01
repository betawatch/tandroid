// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class rq8 extends sb9 {
    public final /* synthetic */ hp8 c;

    public rq8(hp8 hp8Var) {
        this.c = hp8Var;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return false;
    }

    @Override // bc9
    public final int b() {
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        ArrayList arrayList = this.c.f3;
        if (arrayList.isEmpty()) {
            return;
        }
        tq8 tq8Var = (tq8) yc9Var.a;
        tq8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        tq8Var.s = true;
        tq8Var.a(!r2.k3, false, false);
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        tq8 tq8Var = new tq8(this.c, viewGroup.getContext());
        tq8Var.setLayoutParams(new kc9(-1, -2));
        return new db9(tq8Var);
    }
}
