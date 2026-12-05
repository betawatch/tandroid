// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qs8 extends sd9 {
    public final /* synthetic */ gr8 c;

    public qs8(gr8 gr8Var) {
        this.c = gr8Var;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return false;
    }

    @Override // yd9
    public final int b() {
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        ArrayList arrayList = this.c.f3;
        if (arrayList.isEmpty()) {
            return;
        }
        ss8 ss8Var = (ss8) ue9Var.a;
        ss8Var.r = (TLRPC.Document) arrayList.get(i % arrayList.size());
        ss8Var.s = true;
        ss8Var.a(!r2.k3, false, false);
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        ss8 ss8Var = new ss8(this.c, viewGroup.getContext());
        ss8Var.setLayoutParams(new ge9(-1, -2));
        return new dd9(ss8Var);
    }
}
