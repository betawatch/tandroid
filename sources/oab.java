// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        qs qsVar = (qs) pd9Var.a;
        ArrayList arrayList = this.d.c;
        qsVar.b((TLRPC.StickerSetCovered) arrayList.get(i), i != arrayList.size() - 1);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        qs qsVar = new qs(this.c, false);
        qsVar.setLayoutParams(new bd9(-1, ol.M(82.0f)));
        return new wb9(qsVar);
    }
}
