// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ew8 implements zd2 {
    public final /* synthetic */ jl3 a;
    public final /* synthetic */ fw8 b;

    public ew8(fw8 fw8Var, jl3 jl3Var) {
        this.b = fw8Var;
        this.a = jl3Var;
    }

    @Override // zd2
    public final void b(int i, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.Q1 = true;
        this.a.removeSelfFromStack();
        ws7 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = ws7.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override // zd2
    public final void a(s8d s8dVar) {
    }
}
