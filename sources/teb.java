// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class teb extends fg9 {
    public final Activity c;
    public final /* synthetic */ ueb d;

    public teb(ueb uebVar, Activity activity) {
        this.d = uebVar;
        this.c = activity;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return false;
    }

    @Override // lg9
    public final int b() {
        return this.d.c.size();
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        dt dtVar = (dt) hh9Var.a;
        ArrayList arrayList = this.d.c;
        dtVar.b((TLRPC.StickerSetCovered) arrayList.get(i), i != arrayList.size() - 1);
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        dt dtVar = new dt(this.c, false);
        dtVar.setLayoutParams(new tg9(-1, bm.M(82.0f)));
        return new qf9(dtVar);
    }
}
