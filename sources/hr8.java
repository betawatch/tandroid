// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class hr8 extends lc9 {
    public final /* synthetic */ xp8 c;

    public hr8(xp8 xp8Var) {
        this.c = xp8Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    @Override // sc9
    public final int b() {
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        ArrayList arrayList = this.c.f3;
        if (arrayList.isEmpty()) {
            return;
        }
        jr8 jr8Var = (jr8) pd9Var.a;
        jr8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        jr8Var.s = true;
        jr8Var.a(!r2.k3, false, false);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        jr8 jr8Var = new jr8(this.c, viewGroup.getContext());
        jr8Var.setLayoutParams(new bd9(-1, -2));
        return new wb9(jr8Var);
    }
}
