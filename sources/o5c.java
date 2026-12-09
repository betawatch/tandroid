// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class o5c extends gf9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public n5c e;
    public int f;
    public final /* synthetic */ p5c h;

    public o5c(p5c p5cVar) {
        this.h = p5cVar;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    @Override // mf9
    public final int b() {
        return this.c.size();
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        ni5 ni5Var = (ni5) ig9Var.a;
        ni5Var.e(chat, chat.title, str, i != arrayList.size() - 1);
        ni5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        return new re9(new ni5(viewGroup.getContext(), 1, 0, false));
    }
}
