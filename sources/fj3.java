// default package

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fj3 extends ml3 {
    public final /* synthetic */ al3 c0;
    public final /* synthetic */ bl3 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj3(bl3 bl3Var, bl3 bl3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, al3 al3Var) {
        super(bl3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.d0 = bl3Var;
        this.c0 = al3Var;
    }

    @Override // ml3
    public final void K() {
        this.d0.presentFragment(new ct());
    }

    @Override // ml3
    public final void L() {
        bl3 bl3Var = this.d0;
        ie ieVar = new ie(3, null, bl3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = bl3Var.H;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle j = ow6.j(0, "step");
            Boolean bool = bl3Var.H.has_username;
            if (bool != null) {
                j.putBoolean("forcePublic", bool.booleanValue());
            }
            gj1 gj1Var = new gj1(j);
            gj1Var.v0 = new p((Object) bl3Var, (Object) gj1Var, (Object) ieVar, (byte) 8);
            bl3Var.presentFragment(gj1Var);
            return;
        }
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = bl3Var.H.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{bl3Var.getUserConfig().e()} : new long[]{bl3Var.getUserConfig().e(), bl3Var.I});
            Boolean bool3 = bl3Var.H.forum;
            bundle.putInt("chatType", (bool3 == null || !bool3.booleanValue()) ? 4 : 5);
            bundle.putBoolean("canToggleTopics", false);
            re5 re5Var = new re5(bundle);
            re5Var.Z = new xj3(bl3Var, ieVar);
            bl3Var.presentFragment(re5Var);
        }
    }

    @Override // ml3
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.d0).currentAccount;
        ye7.t1(i).H3(null, user, null, 0, null, false, false);
    }

    @Override // ml3
    public final boolean O() {
        return this.d0.T0 == 0;
    }

    @Override // ml3, aa9
    public final void f() {
        b();
        int i = al3.M;
        try {
            super.f();
        } catch (Exception e) {
            fd4.g(e, true);
        }
        bl3 bl3Var = this.d0;
        if (bl3Var.T0 == 15) {
            bl3Var.k0.setVisibility(this.V ? 8 : 0);
        }
    }

    @Override // ml3, tg3
    public final void o(xg3 xg3Var) {
        int i;
        if (xg3Var.getMessage() != null) {
            bl3 bl3Var = this.d0;
            s1c s1cVar = bl3Var.getMessagesController().h4;
            long j = -xg3Var.getDialogId();
            i = ((e) bl3Var).currentAccount;
            TLRPC.TL_forumTopic f = s1cVar.f(j, s67.b2(i, xg3Var.getMessage().k, true, false));
            if (f != null) {
                if (bl3Var.n2) {
                    bl3Var.k3(xg3Var.getDialogId(), f.id, false, null);
                } else {
                    up4.n(bl3Var, -xg3Var.getDialogId(), f, 0);
                }
            }
        }
    }

    @Override // ml3, tg3
    public final void v(xg3 xg3Var) {
        al3 al3Var = this.c0;
        al3Var.a.getClass();
        this.d0.D4(xg3Var, RecyclerView.S(xg3Var), 0.0f, al3Var.d);
    }
}
