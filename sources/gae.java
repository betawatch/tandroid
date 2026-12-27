// default package

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gae extends fp9 {
    public final /* synthetic */ nae a;

    public gae(nae naeVar) {
        this.a = naeVar;
    }

    @Override // fp9
    public final void a(RecyclerView recyclerView, int i) {
        fp9 fp9Var = this.a.H;
        if (fp9Var != null) {
            fp9Var.a(recyclerView, i);
        }
    }

    @Override // fp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        nae naeVar = this.a;
        mae maeVar = naeVar.s;
        dae daeVar = naeVar.n;
        fp9 fp9Var = naeVar.H;
        if (fp9Var != null) {
            fp9Var.b(daeVar, i, i2);
        }
        if (i2 <= 0 || daeVar.getAdapter() != maeVar || !naeVar.N || maeVar.r || maeVar.s) {
            return;
        }
        if (naeVar.r.M0() >= ((maeVar.x + 1) - ((maeVar.w + 1) * 10)) - 1) {
            nae naeVar2 = maeVar.y;
            if (!naeVar2.N || maeVar.r || maeVar.s) {
                return;
            }
            maeVar.r = true;
            g7d g7dVar = new g7d();
            g7dVar.offset = maeVar.n.size();
            g7dVar.limit = 40;
            ConnectionsManager.getInstance(naeVar2.a).sendRequest(g7dVar, new sja(maeVar, (byte) 17));
        }
    }
}
