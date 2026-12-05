// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class acb extends sd9 {
    public final Activity c;
    public final /* synthetic */ bcb d;

    public acb(bcb bcbVar, Activity activity) {
        this.d = bcbVar;
        this.c = activity;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return false;
    }

    @Override // yd9
    public final int b() {
        return this.d.c.size();
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        rs rsVar = (rs) ue9Var.a;
        ArrayList arrayList = this.d.c;
        rsVar.b((TLRPC.StickerSetCovered) arrayList.get(i), i != arrayList.size() - 1);
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        rs rsVar = new rs(this.c, false);
        rsVar.setLayoutParams(new ge9(-1, pl.M(82.0f)));
        return new dd9(rsVar);
    }
}
