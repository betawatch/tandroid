// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class neb extends zf9 {
    public final Activity c;
    public final /* synthetic */ oeb d;

    public neb(oeb oebVar, Activity activity) {
        this.d = oebVar;
        this.c = activity;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return false;
    }

    @Override // fg9
    public final int b() {
        return this.d.c.size();
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        dt dtVar = (dt) bh9Var.a;
        ArrayList arrayList = this.d.c;
        dtVar.b((TLRPC.StickerSetCovered) arrayList.get(i), i != arrayList.size() - 1);
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        dt dtVar = new dt(this.c, false);
        dtVar.setLayoutParams(new ng9(-1, bm.M(82.0f)));
        return new kf9(dtVar);
    }
}
