// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class job extends to9 {
    public final Activity c;
    public final /* synthetic */ kob d;

    public job(kob kobVar, Activity activity) {
        this.d = kobVar;
        this.c = activity;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    @Override // zo9
    public final int b() {
        return this.d.c.size();
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        fu fuVar = (fu) vp9Var.a;
        ArrayList arrayList = this.d.c;
        fuVar.b((TLRPC.StickerSetCovered) arrayList.get(i), i != arrayList.size() - 1);
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        fu fuVar = new fu(this.c, false);
        fuVar.setLayoutParams(new hp9(-1, cn.M(82.0f)));
        return new eo9(fuVar);
    }
}
