// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qzb extends k99 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public pzb e;
    public int f;
    public final /* synthetic */ rzb h;

    public qzb(rzb rzbVar) {
        this.h = rzbVar;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return true;
    }

    @Override // r99
    public final int b() {
        return this.c.size();
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        zd5 zd5Var = (zd5) na9Var.a;
        zd5Var.e(chat, chat.title, str, i != arrayList.size() - 1);
        zd5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        return new v89(new zd5(viewGroup.getContext(), 1, 0, false));
    }
}
