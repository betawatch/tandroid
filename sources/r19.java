// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class r19 extends an9 {
    public final /* synthetic */ g09 c;

    public r19(g09 g09Var) {
        this.c = g09Var;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return false;
    }

    @Override // gn9
    public final int b() {
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        ArrayList arrayList = this.c.j3;
        if (arrayList.isEmpty()) {
            return;
        }
        t19 t19Var = (t19) co9Var.a;
        t19Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        t19Var.s = true;
        t19Var.a(!r2.o3, false, false);
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        t19 t19Var = new t19(this.c, viewGroup.getContext());
        t19Var.setLayoutParams(new on9(-1, -2));
        return new lm9(t19Var);
    }
}
