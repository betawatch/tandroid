// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class c1e extends no9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public b1e e;
    public int f;
    public final /* synthetic */ d1e h;

    public c1e(d1e d1eVar) {
        this.h = d1eVar;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    @Override // to9
    public final int b() {
        return this.c.size();
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        dp5 dp5Var = (dp5) pp9Var.a;
        dp5Var.e(chat, chat.title, str, i != arrayList.size() - 1);
        dp5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        return new yn9(new dp5(viewGroup.getContext(), 1, 0, false));
    }
}
