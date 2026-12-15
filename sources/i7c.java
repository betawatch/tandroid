// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class i7c extends cg9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public h7c e;
    public int f;
    public final /* synthetic */ j7c h;

    public i7c(j7c j7cVar) {
        this.h = j7cVar;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    @Override // ig9
    public final int b() {
        return this.c.size();
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        jj5 jj5Var = (jj5) eh9Var.a;
        jj5Var.e(chat, chat.title, str, i != arrayList.size() - 1);
        jj5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        return new nf9(new jj5(viewGroup.getContext(), 1, 0, false));
    }
}
