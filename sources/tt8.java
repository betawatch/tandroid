// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tt8 extends xe9 {
    public final /* synthetic */ is8 c;

    public tt8(is8 is8Var) {
        this.c = is8Var;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return false;
    }

    @Override // df9
    public final int b() {
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        ArrayList arrayList = this.c.g3;
        if (arrayList.isEmpty()) {
            return;
        }
        vt8 vt8Var = (vt8) zf9Var.a;
        vt8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        vt8Var.s = true;
        vt8Var.a(!r2.l3, false, false);
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        vt8 vt8Var = new vt8(this.c, viewGroup.getContext());
        vt8Var.setLayoutParams(new lf9(-1, -2));
        return new ie9(vt8Var);
    }
}
