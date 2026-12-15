// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qeb extends cg9 {
    public final Activity c;
    public final /* synthetic */ reb d;

    public qeb(reb rebVar, Activity activity) {
        this.d = rebVar;
        this.c = activity;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return false;
    }

    @Override // ig9
    public final int b() {
        return this.d.c.size();
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        dt dtVar = (dt) eh9Var.a;
        ArrayList arrayList = this.d.c;
        dtVar.b((TLRPC.StickerSetCovered) arrayList.get(i), i != arrayList.size() - 1);
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        dt dtVar = new dt(this.c, false);
        dtVar.setLayoutParams(new qg9(-1, bm.M(82.0f)));
        return new nf9(dtVar);
    }
}
