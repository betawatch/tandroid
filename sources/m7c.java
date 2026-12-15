// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class m7c extends fg9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public l7c e;
    public int f;
    public final /* synthetic */ n7c h;

    public m7c(n7c n7cVar) {
        this.h = n7cVar;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return true;
    }

    @Override // lg9
    public final int b() {
        return this.c.size();
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        mj5 mj5Var = (mj5) hh9Var.a;
        mj5Var.e(chat, chat.title, str, i != arrayList.size() - 1);
        mj5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        return new qf9(new mj5(viewGroup.getContext(), 1, 0, false));
    }
}
