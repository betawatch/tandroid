// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi3 implements ul3, qw2 {
    public final /* synthetic */ ki3 a;

    public /* synthetic */ gi3(ki3 ki3Var) {
        this.a = ki3Var;
    }

    @Override // ul3
    public final boolean F() {
        return false;
    }

    @Override // qw2
    public final void b(TLRPC.User user) {
        this.a.r0(user);
    }

    @Override // ul3
    public final boolean t(am3 am3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z7c z7cVar) {
        if (arrayList.isEmpty()) {
            return true;
        }
        long j = ((yk7) arrayList.get(0)).a;
        if (!fi3.D(j)) {
            return true;
        }
        ki3 ki3Var = this.a;
        ki3Var.r0(ki3Var.getMessagesController().X1(Long.valueOf(j)));
        return true;
    }

    @Override // ul3
    public final boolean u(am3 am3Var) {
        return false;
    }
}
