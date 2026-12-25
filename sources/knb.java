// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class knb extends tn9 {
    public final Activity c;
    public final /* synthetic */ lnb d;

    public knb(lnb lnbVar, Activity activity) {
        this.d = lnbVar;
        this.c = activity;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    @Override // zn9
    public final int b() {
        return this.d.c.size();
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        fu fuVar = (fu) vo9Var.a;
        ArrayList arrayList = this.d.c;
        fuVar.b((TLRPC.StickerSetCovered) arrayList.get(i), i != arrayList.size() - 1);
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        fu fuVar = new fu(this.c, false);
        fuVar.setLayoutParams(new ho9(-1, cn.M(82.0f)));
        return new en9(fuVar);
    }
}
