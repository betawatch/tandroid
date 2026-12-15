// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class k7c extends dg9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public j7c e;
    public int f;
    public final /* synthetic */ l7c h;

    public k7c(l7c l7cVar) {
        this.h = l7cVar;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return true;
    }

    @Override // jg9
    public final int b() {
        return this.c.size();
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        kj5 kj5Var = (kj5) fh9Var.a;
        kj5Var.e(chat, chat.title, str, i != arrayList.size() - 1);
        kj5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        return new of9(new kj5(viewGroup.getContext(), 1, 0, false));
    }
}
