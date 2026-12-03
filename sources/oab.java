// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class oab extends lc9 {
    public final Activity c;
    public final /* synthetic */ pab d;

    public oab(pab pabVar, Activity activity) {
        this.d = pabVar;
        this.c = activity;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    @Override // sc9
    public final int b() {
        return this.d.c.size();
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        rs rsVar = (rs) pd9Var.a;
        ArrayList arrayList = this.d.c;
        rsVar.b((TLRPC.StickerSetCovered) arrayList.get(i), i != arrayList.size() - 1);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        rs rsVar = new rs(this.c, false);
        rsVar.setLayoutParams(new bd9(-1, pl.M(82.0f)));
        return new wb9(rsVar);
    }
}
