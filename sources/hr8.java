// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hr8 extends qb9 {
    public final /* synthetic */ aq8 c;

    public hr8(aq8 aq8Var) {
        this.c = aq8Var;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return false;
    }

    @Override // vb9
    public final int b() {
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        ArrayList arrayList = this.c.i3;
        if (arrayList.isEmpty()) {
            return;
        }
        jr8 jr8Var = (jr8) rc9Var.a;
        jr8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        jr8Var.s = true;
        jr8Var.a(!r2.n3, false, false);
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        jr8 jr8Var = new jr8(this.c, viewGroup.getContext());
        jr8Var.setLayoutParams(new dc9(-1, -2));
        return new bb9(jr8Var);
    }
}
