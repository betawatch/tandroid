// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi3 implements rl3, nw2 {
    public final /* synthetic */ fi3 a;

    public /* synthetic */ bi3(fi3 fi3Var) {
        this.a = fi3Var;
    }

    @Override // rl3
    public final boolean F() {
        return false;
    }

    @Override // nw2
    public final void b(TLRPC.User user) {
        this.a.q0(user);
    }

    @Override // rl3
    public final boolean s(xl3 xl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l7c l7cVar) {
        if (arrayList.isEmpty()) {
            return true;
        }
        long j = ((fk7) arrayList.get(0)).a;
        if (!ai3.D(j)) {
            return true;
        }
        fi3 fi3Var = this.a;
        fi3Var.q0(fi3Var.getMessagesController().X1(Long.valueOf(j)));
        return true;
    }

    @Override // rl3
    public final boolean u(xl3 xl3Var) {
        return false;
    }
}
