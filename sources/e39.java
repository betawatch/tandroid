// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class e39 extends to9 {
    public final /* synthetic */ t19 c;

    public e39(t19 t19Var) {
        this.c = t19Var;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    @Override // zo9
    public final int b() {
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        ArrayList arrayList = this.c.i3;
        if (arrayList.isEmpty()) {
            return;
        }
        g39 g39Var = (g39) vp9Var.a;
        g39Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        g39Var.s = true;
        g39Var.a(!r2.n3, false, false);
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        g39 g39Var = new g39(this.c, viewGroup.getContext());
        g39Var.setLayoutParams(new hp9(-1, -2));
        return new eo9(g39Var);
    }
}
