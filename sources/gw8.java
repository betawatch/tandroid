// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gw8 extends bh9 {
    public final /* synthetic */ xu8 c;

    public gw8(xu8 xu8Var) {
        this.c = xu8Var;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    @Override // gh9
    public final int b() {
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        ArrayList arrayList = this.c.i3;
        if (arrayList.isEmpty()) {
            return;
        }
        iw8 iw8Var = (iw8) ci9Var.a;
        iw8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        iw8Var.s = true;
        iw8Var.a(!r2.n3, false, false);
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        iw8 iw8Var = new iw8(this.c, viewGroup.getContext());
        iw8Var.setLayoutParams(new oh9(-1, -2));
        return new mg9(iw8Var);
    }
}
