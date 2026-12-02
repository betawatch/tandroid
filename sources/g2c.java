// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class g2c extends tb9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public f2c e;
    public int f;
    public final /* synthetic */ h2c h;

    public g2c(h2c h2cVar) {
        this.h = h2cVar;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    @Override // cc9
    public final int b() {
        return this.c.size();
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        ag5 ag5Var = (ag5) zc9Var.a;
        ag5Var.e(chat, chat.title, str, i != arrayList.size() - 1);
        ag5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        return new eb9(new ag5(viewGroup.getContext(), 1, 0, false));
    }
}
