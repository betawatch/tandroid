// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qzd extends on9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public pzd e;
    public int f;
    public final /* synthetic */ rzd h;

    public qzd(rzd rzdVar) {
        this.h = rzdVar;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return true;
    }

    @Override // un9
    public final int b() {
        return this.c.size();
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        bp5 bp5Var = (bp5) qo9Var.a;
        bp5Var.e(chat, chat.title, str, i != arrayList.size() - 1);
        bp5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        return new zm9(new bp5(viewGroup.getContext(), 1, 0, false));
    }
}
