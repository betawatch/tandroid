// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class j7b extends k99 {
    public final Activity c;
    public final /* synthetic */ k7b d;

    public j7b(k7b k7bVar, Activity activity) {
        this.d = k7bVar;
        this.c = activity;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return false;
    }

    @Override // r99
    public final int b() {
        return this.d.c.size();
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        es esVar = (es) na9Var.a;
        ArrayList arrayList = this.d.c;
        esVar.b((TLRPC.StickerSetCovered) arrayList.get(i), i != arrayList.size() - 1);
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        es esVar = new es(this.c, false);
        esVar.setLayoutParams(new z99(-1, gl.M(82.0f)));
        return new v89(esVar);
    }
}
