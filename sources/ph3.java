// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ph3 extends zeb {
    public final /* synthetic */ xh3 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ph3(xh3 xh3Var) {
        super(null, false);
        this.S = xh3Var;
    }

    @Override // zeb
    public final boolean c(TLRPC.Chat chat, TLRPC.User user) {
        return (((chat == null || chat.linked_community_id == 0) && (user == null || user.linked_community_id == 0)) || this.S.O0) ? false : true;
    }

    @Override // zeb
    public final boolean d(long j) {
        xh3 xh3Var = this.S;
        am3 am3Var = xh3Var.D4;
        if (am3Var == null || xh3Var.O0) {
            return false;
        }
        int i = xh3Var.F0;
        if (j > 0) {
            TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(j));
            if (X1 == null || X1.linked_community_id == 0) {
                return false;
            }
            am3Var.showDialog(new wq2(am3Var, X1.linked_community_id));
            return true;
        }
        TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-j));
        if (M0 == null || M0.linked_community_id == 0) {
            return false;
        }
        am3Var.showDialog(new wq2(am3Var, M0.linked_community_id));
        return true;
    }

    @Override // zeb
    public final void e() {
        xh3 xh3Var = this.S;
        th3 th3Var = xh3Var.d0;
        if (th3Var == null) {
            return;
        }
        th3Var.v(xh3Var);
    }

    @Override // zeb
    public final void f(long j) {
        xh3 xh3Var = this.S;
        th3 th3Var = xh3Var.d0;
        if (th3Var == null) {
            return;
        }
        if (xh3Var.J0 != 0) {
            th3Var.s();
        } else {
            th3Var.k(xh3Var);
        }
    }
}
