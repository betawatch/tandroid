// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class jm3 implements yp3, iz2 {
    public final /* synthetic */ nm3 a;

    public /* synthetic */ jm3(nm3 nm3Var) {
        this.a = nm3Var;
    }

    @Override // yp3
    public final boolean J() {
        return false;
    }

    @Override // iz2
    public final void b(TLRPC.User user) {
        this.a.y0(user);
    }

    @Override // yp3
    public final boolean t(eq3 eq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, gjc gjcVar) {
        if (arrayList.isEmpty()) {
            return true;
        }
        long j = ((ps7) arrayList.get(0)).a;
        if (!im3.D(j)) {
            return true;
        }
        nm3 nm3Var = this.a;
        nm3Var.y0(nm3Var.getMessagesController().b2(Long.valueOf(j)));
        return true;
    }

    @Override // yp3
    public final boolean v(eq3 eq3Var) {
        return false;
    }
}
