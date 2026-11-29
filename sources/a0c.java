// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class a0c extends t99 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public zzb e;
    public int f;
    public final /* synthetic */ b0c h;

    public a0c(b0c b0cVar) {
        this.h = b0cVar;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    @Override // aa9
    public final int b() {
        return this.c.size();
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        ue5 ue5Var = (ue5) xa9Var.a;
        ue5Var.e(chat, chat.title, str, i != arrayList.size() - 1);
        ue5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        return new e99(new ue5(viewGroup.getContext(), 1, 0, false));
    }
}
