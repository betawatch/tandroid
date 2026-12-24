// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ogb extends ai9 {
    public final Activity c;
    public final /* synthetic */ pgb d;

    public ogb(pgb pgbVar, Activity activity) {
        this.d = pgbVar;
        this.c = activity;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    @Override // gi9
    public final int b() {
        return this.d.c.size();
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        dt dtVar = (dt) cj9Var.a;
        ArrayList arrayList = this.d.c;
        dtVar.b((TLRPC.StickerSetCovered) arrayList.get(i), i != arrayList.size() - 1);
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        dt dtVar = new dt(this.c, false);
        dtVar.setLayoutParams(new oi9(-1, bm.M(82.0f)));
        return new lh9(dtVar);
    }
}
