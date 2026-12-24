// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lm3 implements aq3, kz2 {
    public final /* synthetic */ pm3 a;

    public /* synthetic */ lm3(pm3 pm3Var) {
        this.a = pm3Var;
    }

    @Override // aq3
    public final boolean J() {
        return false;
    }

    @Override // kz2
    public final void b(TLRPC.User user) {
        this.a.y0(user);
    }

    @Override // aq3
    public final boolean t(gq3 gq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, qkc qkcVar) {
        if (arrayList.isEmpty()) {
            return true;
        }
        long j = ((dt7) arrayList.get(0)).a;
        if (!km3.D(j)) {
            return true;
        }
        pm3 pm3Var = this.a;
        pm3Var.y0(pm3Var.getMessagesController().a2(Long.valueOf(j)));
        return true;
    }

    @Override // aq3
    public final boolean v(gq3 gq3Var) {
        return false;
    }
}
