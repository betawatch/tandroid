// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class bdb extends xe9 {
    public final Activity c;
    public final /* synthetic */ cdb d;

    public bdb(cdb cdbVar, Activity activity) {
        this.d = cdbVar;
        this.c = activity;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return false;
    }

    @Override // df9
    public final int b() {
        return this.d.c.size();
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        ct ctVar = (ct) zf9Var.a;
        ArrayList arrayList = this.d.c;
        ctVar.b((TLRPC.StickerSetCovered) arrayList.get(i), i != arrayList.size() - 1);
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        ct ctVar = new ct(this.c, false);
        ctVar.setLayoutParams(new lf9(-1, am.M(82.0f)));
        return new ie9(ctVar);
    }
}
