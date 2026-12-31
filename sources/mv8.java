// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mv8 implements zd2 {
    public final /* synthetic */ iqb a;
    public final /* synthetic */ ce2 b;
    public final /* synthetic */ ProfileActivity c;

    public mv8(ProfileActivity profileActivity, iqb iqbVar, ce2 ce2Var) {
        this.c = profileActivity;
        this.a = iqbVar;
        this.b = ce2Var;
    }

    @Override // zd2
    public final void a(s8d s8dVar) {
        ProfileActivity profileActivity = this.c;
        profileActivity.P.m(-profileActivity.i1, s8dVar, profileActivity.I2.megagroup ? 10 : 9);
    }

    @Override // zd2
    public final void b(int i, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        iqb iqbVar;
        ProfileActivity profileActivity = this.c;
        profileActivity.removeSelfFromStack();
        s8d b2 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
        if (b2 == null || (iqbVar = this.a) == null || profileActivity.h1 == 0) {
            return;
        }
        ce2 ce2Var = this.b;
        if (!ce2Var.U || ce2Var.getParentLayout() == null) {
            return;
        }
        for (e eVar : ce2Var.getParentLayout().getFragmentStack()) {
            if (eVar instanceof vg1) {
                vg1 vg1Var = (vg1) eVar;
                vg1Var.h1();
                pm.h3(new ky7(vg1Var, b2, iqbVar, (byte) 28));
                return;
            }
        }
    }
}
