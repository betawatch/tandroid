// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class cob extends no9 {
    public final Activity c;
    public final /* synthetic */ dob d;

    public cob(dob dobVar, Activity activity) {
        this.d = dobVar;
        this.c = activity;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return false;
    }

    @Override // to9
    public final int b() {
        return this.d.c.size();
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        du duVar = (du) pp9Var.a;
        ArrayList arrayList = this.d.c;
        duVar.b((TLRPC.StickerSetCovered) arrayList.get(i), i != arrayList.size() - 1);
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        du duVar = new du(this.c, false);
        duVar.setLayoutParams(new bp9(-1, an.M(82.0f)));
        return new yn9(duVar);
    }
}
