// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class gdb extends gf9 {
    public final Activity c;
    public final /* synthetic */ hdb d;

    public gdb(hdb hdbVar, Activity activity) {
        this.d = hdbVar;
        this.c = activity;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return false;
    }

    @Override // mf9
    public final int b() {
        return this.d.c.size();
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        ct ctVar = (ct) ig9Var.a;
        ArrayList arrayList = this.d.c;
        ctVar.b((TLRPC.StickerSetCovered) arrayList.get(i), i != arrayList.size() - 1);
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        ct ctVar = new ct(this.c, false);
        ctVar.setLayoutParams(new uf9(-1, bm.M(82.0f)));
        return new re9(ctVar);
    }
}
