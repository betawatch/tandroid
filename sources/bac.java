// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class bac extends ai9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public aac e;
    public int f;
    public final /* synthetic */ cac h;

    public bac(cac cacVar) {
        this.h = cacVar;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    @Override // gi9
    public final int b() {
        return this.c.size();
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        xj5 xj5Var = (xj5) cj9Var.a;
        xj5Var.e(chat, chat.title, str, i != arrayList.size() - 1);
        xj5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        return new lh9(new xj5(viewGroup.getContext(), 1, 0, false));
    }
}
