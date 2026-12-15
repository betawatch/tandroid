// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class reb extends dg9 {
    public final Activity c;
    public final /* synthetic */ seb d;

    public reb(seb sebVar, Activity activity) {
        this.d = sebVar;
        this.c = activity;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return false;
    }

    @Override // jg9
    public final int b() {
        return this.d.c.size();
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        dt dtVar = (dt) fh9Var.a;
        ArrayList arrayList = this.d.c;
        dtVar.b((TLRPC.StickerSetCovered) arrayList.get(i), i != arrayList.size() - 1);
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        dt dtVar = new dt(this.c, false);
        dtVar.setLayoutParams(new rg9(-1, bm.M(82.0f)));
        return new of9(dtVar);
    }
}
