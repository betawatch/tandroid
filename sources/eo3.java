// default package

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class eo3 extends kq3 {
    public final /* synthetic */ yp3 f0;
    public final /* synthetic */ zp3 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eo3(zp3 zp3Var, zp3 zp3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, yp3 yp3Var) {
        super(zp3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.g0 = zp3Var;
        this.f0 = yp3Var;
    }

    @Override // kq3
    public final void K() {
        this.g0.presentFragment(new bu());
    }

    @Override // kq3
    public final void L() {
        zp3 zp3Var = this.g0;
        df dfVar = new df(3, null, zp3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = zp3Var.K;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle i = de9.i(0, "step");
            Boolean bool = zp3Var.K.has_username;
            if (bool != null) {
                i.putBoolean("forcePublic", bool.booleanValue());
            }
            fl1 fl1Var = new fl1(i);
            fl1Var.x0 = new o((Object) zp3Var, (Object) fl1Var, (Object) dfVar, (byte) 8);
            zp3Var.presentFragment(fl1Var);
            return;
        }
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = zp3Var.K.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{zp3Var.getUserConfig().e()} : new long[]{zp3Var.getUserConfig().e(), zp3Var.L});
            Boolean bool3 = zp3Var.K.forum;
            bundle.putInt("chatType", (bool3 == null || !bool3.booleanValue()) ? 4 : 5);
            bundle.putBoolean("canToggleTopics", false);
            ap5 ap5Var = new ap5(bundle);
            ap5Var.a0 = new wo3(zp3Var, dfVar);
            zp3Var.presentFragment(ap5Var);
        }
    }

    @Override // kq3
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.g0).currentAccount;
        kq7.w1(i).N3(null, user, null, 0, null, false, false);
    }

    @Override // kq3
    public final boolean O() {
        return this.g0.W0 == 0;
    }

    @Override // kq3, to9
    public final void f() {
        b();
        int i = yp3.P;
        try {
            super.f();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        zp3 zp3Var = this.g0;
        if (zp3Var.W0 == 15) {
            zp3Var.n0.setVisibility(this.Y ? 8 : 0);
        }
    }

    @Override // kq3, rl3
    public final void o(vl3 vl3Var) {
        int i;
        if (vl3Var.getMessage() != null) {
            zp3 zp3Var = this.g0;
            u2e u2eVar = zp3Var.getMessagesController().m4;
            long j = -vl3Var.getDialogId();
            i = ((e) zp3Var).currentAccount;
            TLRPC.TL_forumTopic g = u2eVar.g(j, vh7.i2(i, vl3Var.getMessage().k, true, false));
            if (g != null) {
                if (zp3Var.q2) {
                    zp3Var.r3(vl3Var.getDialogId(), g.id, false, null);
                } else {
                    jx4.m(zp3Var, -vl3Var.getDialogId(), g, 0);
                }
            }
        }
    }

    @Override // kq3, rl3
    public final void v(vl3 vl3Var) {
        yp3 yp3Var = this.f0;
        yp3Var.a.getClass();
        this.g0.L4(vl3Var, RecyclerView.U(vl3Var), 0.0f, yp3Var.d);
    }
}
