// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class u4c extends be9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public t4c e;
    public int f;
    public final /* synthetic */ v4c h;

    public u4c(v4c v4cVar) {
        this.h = v4cVar;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    @Override // ie9
    public final int b() {
        return this.c.size();
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        jh5 jh5Var = (jh5) ef9Var.a;
        jh5Var.e(chat, chat.title, str, i != arrayList.size() - 1);
        jh5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        return new md9(new jh5(viewGroup.getContext(), 1, 0, false));
    }
}
