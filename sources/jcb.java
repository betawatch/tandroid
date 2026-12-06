// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jcb extends be9 {
    public final Activity c;
    public final /* synthetic */ kcb d;

    public jcb(kcb kcbVar, Activity activity) {
        this.d = kcbVar;
        this.c = activity;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return false;
    }

    @Override // ie9
    public final int b() {
        return this.d.c.size();
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        ws wsVar = (ws) ef9Var.a;
        ArrayList arrayList = this.d.c;
        wsVar.b((TLRPC.StickerSetCovered) arrayList.get(i), i != arrayList.size() - 1);
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        ws wsVar = new ws(this.c, false);
        wsVar.setLayoutParams(new qe9(-1, ul.M(82.0f)));
        return new md9(wsVar);
    }
}
