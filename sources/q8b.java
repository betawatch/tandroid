// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class q8b extends qa9 {
    public final Activity c;
    public final /* synthetic */ r8b d;

    public q8b(r8b r8bVar, Activity activity) {
        this.d = r8bVar;
        this.c = activity;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return false;
    }

    @Override // xa9
    public final int b() {
        return this.d.c.size();
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        es esVar = (es) ub9Var.a;
        ArrayList arrayList = this.d.c;
        esVar.b((TLRPC.StickerSetCovered) arrayList.get(i), i != arrayList.size() - 1);
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        es esVar = new es(this.c, false);
        esVar.setLayoutParams(new gb9(-1, hl.M(82.0f)));
        return new ba9(esVar);
    }
}
