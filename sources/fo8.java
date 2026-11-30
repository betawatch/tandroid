// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fo8 extends k99 {
    public final /* synthetic */ um8 c;

    public fo8(um8 um8Var) {
        this.c = um8Var;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return false;
    }

    @Override // r99
    public final int b() {
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        ArrayList arrayList = this.c.f3;
        if (arrayList.isEmpty()) {
            return;
        }
        ho8 ho8Var = (ho8) na9Var.a;
        ho8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        ho8Var.s = true;
        ho8Var.a(!r2.k3, false, false);
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        ho8 ho8Var = new ho8(this.c, viewGroup.getContext());
        ho8Var.setLayoutParams(new z99(-1, -2));
        return new v89(ho8Var);
    }
}
