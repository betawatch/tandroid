// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dnb extends on9 {
    public final Activity c;
    public final /* synthetic */ enb d;

    public dnb(enb enbVar, Activity activity) {
        this.d = enbVar;
        this.c = activity;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return false;
    }

    @Override // un9
    public final int b() {
        return this.d.c.size();
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        du duVar = (du) qo9Var.a;
        ArrayList arrayList = this.d.c;
        duVar.b((TLRPC.StickerSetCovered) arrayList.get(i), i != arrayList.size() - 1);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        du duVar = new du(this.c, false);
        duVar.setLayoutParams(new co9(-1, an.M(82.0f)));
        return new zm9(duVar);
    }
}
