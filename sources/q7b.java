// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class q7b extends t99 {
    public final Activity c;
    public final /* synthetic */ r7b d;

    public q7b(r7b r7bVar, Activity activity) {
        this.d = r7bVar;
        this.c = activity;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    @Override // aa9
    public final int b() {
        return this.d.c.size();
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        et etVar = (et) xa9Var.a;
        ArrayList arrayList = this.d.c;
        etVar.b((TLRPC.StickerSetCovered) arrayList.get(i), i != arrayList.size() - 1);
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        et etVar = new et(this.c, false);
        etVar.setLayoutParams(new ja9(-1, hm.L(82.0f)));
        return new e99(etVar);
    }
}
