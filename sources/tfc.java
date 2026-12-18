// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tfc extends an9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public sfc e;
    public int f;
    public final /* synthetic */ ufc h;

    public tfc(ufc ufcVar) {
        this.h = ufcVar;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return true;
    }

    @Override // gn9
    public final int b() {
        return this.c.size();
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        fo5 fo5Var = (fo5) co9Var.a;
        fo5Var.e(chat, chat.title, str, i != arrayList.size() - 1);
        fo5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        return new lm9(new fo5(viewGroup.getContext(), 1, 0, false));
    }
}
