// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class i5c extends xe9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public h5c e;
    public int f;
    public final /* synthetic */ j5c h;

    public i5c(j5c j5cVar) {
        this.h = j5cVar;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    @Override // df9
    public final int b() {
        return this.c.size();
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        mi5 mi5Var = (mi5) zf9Var.a;
        mi5Var.e(chat, chat.title, str, i != arrayList.size() - 1);
        mi5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        return new ie9(new mi5(viewGroup.getContext(), 1, 0, false));
    }
}
