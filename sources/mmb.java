// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class mmb extends an9 {
    public final Activity c;
    public final /* synthetic */ nmb d;

    public mmb(nmb nmbVar, Activity activity) {
        this.d = nmbVar;
        this.c = activity;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return false;
    }

    @Override // gn9
    public final int b() {
        return this.d.c.size();
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        et etVar = (et) co9Var.a;
        ArrayList arrayList = this.d.c;
        etVar.b((TLRPC.StickerSetCovered) arrayList.get(i), i != arrayList.size() - 1);
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        et etVar = new et(this.c, false);
        etVar.setLayoutParams(new on9(-1, cm.M(82.0f)));
        return new lm9(etVar);
    }
}
