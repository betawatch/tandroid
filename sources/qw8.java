// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class qw8 extends ai9 {
    public final /* synthetic */ fv8 c;

    public qw8(fv8 fv8Var) {
        this.c = fv8Var;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    @Override // gi9
    public final int b() {
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        ArrayList arrayList = this.c.f3;
        if (arrayList.isEmpty()) {
            return;
        }
        sw8 sw8Var = (sw8) cj9Var.a;
        sw8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        sw8Var.s = true;
        sw8Var.a(!r2.k3, false, false);
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        sw8 sw8Var = new sw8(this.c, viewGroup.getContext());
        sw8Var.setLayoutParams(new oi9(-1, -2));
        return new lh9(sw8Var);
    }
}
