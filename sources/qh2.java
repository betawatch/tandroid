// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qh2 implements yh5 {
    public final /* synthetic */ ei5 a;
    public final /* synthetic */ zh2 b;

    public qh2(zh2 zh2Var, ei5 ei5Var) {
        this.b = zh2Var;
        this.a = ei5Var;
    }

    @Override // yh5
    public final void g(TLRPC.User user) {
        this.b.y0(user.id, null, null, null, "", true, 0, false);
    }

    @Override // yh5
    public final void h(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        zh2 zh2Var = this.b;
        zh2Var.getMessagesController().l(zh2Var.n, zh2Var, arrayList, i, new cx(this, (byte) 6), new j62((byte) 1), null);
    }
}
