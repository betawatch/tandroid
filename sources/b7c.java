// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class b7c extends zf9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public a7c e;
    public int f;
    public final /* synthetic */ c7c h;

    public b7c(c7c c7cVar) {
        this.h = c7cVar;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    @Override // fg9
    public final int b() {
        return this.c.size();
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        hj5 hj5Var = (hj5) bh9Var.a;
        hj5Var.e(chat, chat.title, str, i != arrayList.size() - 1);
        hj5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        return new kf9(new hj5(viewGroup.getContext(), 1, 0, false));
    }
}
