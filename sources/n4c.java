// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class n4c extends sd9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public m4c e;
    public int f;
    public final /* synthetic */ o4c h;

    public n4c(o4c o4cVar) {
        this.h = o4cVar;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    @Override // yd9
    public final int b() {
        return this.c.size();
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        dh5 dh5Var = (dh5) ue9Var.a;
        dh5Var.e(chat, chat.title, str, i != arrayList.size() - 1);
        dh5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        return new dd9(new dh5(viewGroup.getContext(), 1, 0, false));
    }
}
