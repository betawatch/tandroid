// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class nab extends kc9 {
    public final Activity c;
    public final /* synthetic */ oab d;

    public nab(oab oabVar, Activity activity) {
        this.d = oabVar;
        this.c = activity;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return false;
    }

    @Override // rc9
    public final int b() {
        return this.d.c.size();
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        qs qsVar = (qs) od9Var.a;
        ArrayList arrayList = this.d.c;
        qsVar.b((TLRPC.StickerSetCovered) arrayList.get(i), i != arrayList.size() - 1);
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        qs qsVar = new qs(this.c, false);
        qsVar.setLayoutParams(new ad9(-1, ol.M(82.0f)));
        return new vb9(qsVar);
    }
}
