// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg3 implements ak3, wu2 {
    public final /* synthetic */ ng3 a;

    public /* synthetic */ jg3(ng3 ng3Var) {
        this.a = ng3Var;
    }

    @Override // ak3
    public final boolean E() {
        return false;
    }

    @Override // wu2
    public final void b(TLRPC.User user) {
        this.a.p0(user);
    }

    @Override // ak3
    public final boolean q(gk3 gk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r3c r3cVar) {
        if (arrayList.isEmpty()) {
            return true;
        }
        long j = ((th7) arrayList.get(0)).a;
        if (!ig3.D(j)) {
            return true;
        }
        ng3 ng3Var = this.a;
        ng3Var.p0(ng3Var.getMessagesController().X1(Long.valueOf(j)));
        return true;
    }

    @Override // ak3
    public final boolean s(gk3 gk3Var) {
        return false;
    }
}
