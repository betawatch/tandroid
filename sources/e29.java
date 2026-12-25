// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class e29 extends tn9 {
    public final /* synthetic */ u09 c;

    public e29(u09 u09Var) {
        this.c = u09Var;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    @Override // zn9
    public final int b() {
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        ArrayList arrayList = this.c.i3;
        if (arrayList.isEmpty()) {
            return;
        }
        g29 g29Var = (g29) vo9Var.a;
        g29Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        g29Var.s = true;
        g29Var.a(!r2.n3, false, false);
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        g29 g29Var = new g29(this.c, viewGroup.getContext());
        g29Var.setLayoutParams(new ho9(-1, -2));
        return new en9(g29Var);
    }
}
