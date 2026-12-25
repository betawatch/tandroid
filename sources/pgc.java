// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pgc extends tn9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public ogc e;
    public int f;
    public final /* synthetic */ qgc h;

    public pgc(qgc qgcVar) {
        this.h = qgcVar;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    @Override // zn9
    public final int b() {
        return this.c.size();
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        ip5 ip5Var = (ip5) vo9Var.a;
        ip5Var.e(chat, chat.title, str, i != arrayList.size() - 1);
        ip5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        return new en9(new ip5(viewGroup.getContext(), 1, 0, false));
    }
}
