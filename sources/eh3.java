// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class eh3 extends kcb {
    public final /* synthetic */ mh3 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eh3(mh3 mh3Var) {
        super(null, false);
        this.S = mh3Var;
    }

    @Override // kcb
    public final boolean c(TLRPC.Chat chat, TLRPC.User user) {
        return (((chat == null || chat.linked_community_id == 0) && (user == null || user.linked_community_id == 0)) || this.S.P0) ? false : true;
    }

    @Override // kcb
    public final boolean d(long j) {
        mh3 mh3Var = this.S;
        rl3 rl3Var = mh3Var.E4;
        if (rl3Var == null || mh3Var.P0) {
            return false;
        }
        int i = mh3Var.G0;
        if (j > 0) {
            TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(j));
            if (X1 == null || X1.linked_community_id == 0) {
                return false;
            }
            rl3Var.showDialog(new nq2(rl3Var, X1.linked_community_id));
            return true;
        }
        TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(-j));
        if (M0 == null || M0.linked_community_id == 0) {
            return false;
        }
        rl3Var.showDialog(new nq2(rl3Var, M0.linked_community_id));
        return true;
    }

    @Override // kcb
    public final void e() {
        mh3 mh3Var = this.S;
        ih3 ih3Var = mh3Var.e0;
        if (ih3Var == null) {
            return;
        }
        ih3Var.u(mh3Var);
    }

    @Override // kcb
    public final void f(long j) {
        mh3 mh3Var = this.S;
        ih3 ih3Var = mh3Var.e0;
        if (ih3Var == null) {
            return;
        }
        if (mh3Var.K0 != 0) {
            ih3Var.r();
        } else {
            ih3Var.k(mh3Var);
        }
    }
}
