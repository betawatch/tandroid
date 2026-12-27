// default package

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u8e extends go9 {
    public final /* synthetic */ b9e a;

    public u8e(b9e b9eVar) {
        this.a = b9eVar;
    }

    @Override // go9
    public final void a(RecyclerView recyclerView, int i) {
        go9 go9Var = this.a.H;
        if (go9Var != null) {
            go9Var.a(recyclerView, i);
        }
    }

    @Override // go9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        b9e b9eVar = this.a;
        a9e a9eVar = b9eVar.s;
        r8e r8eVar = b9eVar.n;
        go9 go9Var = b9eVar.H;
        if (go9Var != null) {
            go9Var.b(r8eVar, i, i2);
        }
        if (i2 <= 0 || r8eVar.getAdapter() != a9eVar || !b9eVar.N || a9eVar.r || a9eVar.s) {
            return;
        }
        if (b9eVar.r.M0() >= ((a9eVar.x + 1) - ((a9eVar.w + 1) * 10)) - 1) {
            b9e b9eVar2 = a9eVar.y;
            if (!b9eVar2.N || a9eVar.r || a9eVar.s) {
                return;
            }
            a9eVar.r = true;
            w5d w5dVar = new w5d();
            w5dVar.offset = a9eVar.n.size();
            w5dVar.limit = 40;
            ConnectionsManager.getInstance(b9eVar2.a).sendRequest(w5dVar, new sia(a9eVar, (byte) 17));
        }
    }
}
