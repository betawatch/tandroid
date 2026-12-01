// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class e2c extends sb9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public d2c e;
    public int f;
    public final /* synthetic */ f2c h;

    public e2c(f2c f2cVar) {
        this.h = f2cVar;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    @Override // bc9
    public final int b() {
        return this.c.size();
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        bg5 bg5Var = (bg5) yc9Var.a;
        bg5Var.e(chat, chat.title, str, i != arrayList.size() - 1);
        bg5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        return new db9(new bg5(viewGroup.getContext(), 1, 0, false));
    }
}
