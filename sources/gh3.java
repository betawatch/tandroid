// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gh3 implements vk3, rv2 {
    public final /* synthetic */ kh3 a;

    public /* synthetic */ gh3(kh3 kh3Var) {
        this.a = kh3Var;
    }

    @Override // vk3
    public final boolean E() {
        return false;
    }

    @Override // rv2
    public final void b(TLRPC.User user) {
        this.a.q0(user);
    }

    @Override // vk3
    public final boolean q(bl3 bl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u2c u2cVar) {
        if (arrayList.isEmpty()) {
            return true;
        }
        long j = ((mh7) arrayList.get(0)).a;
        if (!fh3.D(j)) {
            return true;
        }
        kh3 kh3Var = this.a;
        kh3Var.q0(kh3Var.getMessagesController().Y1(Long.valueOf(j)));
        return true;
    }

    @Override // vk3
    public final boolean s(bl3 bl3Var) {
        return false;
    }
}
