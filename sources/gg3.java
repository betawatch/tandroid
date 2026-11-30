// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gg3 implements xj3, uu2 {
    public final /* synthetic */ kg3 a;

    public /* synthetic */ gg3(kg3 kg3Var) {
        this.a = kg3Var;
    }

    @Override // xj3
    public final boolean E() {
        return false;
    }

    @Override // uu2
    public final void b(TLRPC.User user) {
        this.a.o0(user);
    }

    @Override // xj3
    public final boolean q(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, k2c k2cVar) {
        if (arrayList.isEmpty()) {
            return true;
        }
        long j = ((qg7) arrayList.get(0)).a;
        if (!fg3.D(j)) {
            return true;
        }
        kg3 kg3Var = this.a;
        kg3Var.o0(kg3Var.getMessagesController().X1(Long.valueOf(j)));
        return true;
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var) {
        return false;
    }
}
