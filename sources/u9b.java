// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class u9b extends sb9 {
    public final Activity c;
    public final /* synthetic */ v9b d;

    public u9b(v9b v9bVar, Activity activity) {
        this.d = v9bVar;
        this.c = activity;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return false;
    }

    @Override // bc9
    public final int b() {
        return this.d.c.size();
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        ds dsVar = (ds) yc9Var.a;
        ArrayList arrayList = this.d.c;
        dsVar.b((TLRPC.StickerSetCovered) arrayList.get(i), i != arrayList.size() - 1);
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        ds dsVar = new ds(this.c, false);
        dsVar.setLayoutParams(new kc9(-1, gl.M(82.0f)));
        return new db9(dsVar);
    }
}
