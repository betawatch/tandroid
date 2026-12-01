// default package

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class dj3 extends jl3 {
    public final /* synthetic */ xk3 c0;
    public final /* synthetic */ yk3 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj3(yk3 yk3Var, yk3 yk3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, xk3 xk3Var) {
        super(yk3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.d0 = yk3Var;
        this.c0 = xk3Var;
    }

    @Override // jl3
    public final void K() {
        this.d0.presentFragment(new bs());
    }

    @Override // jl3
    public final void L() {
        yk3 yk3Var = this.d0;
        hd hdVar = new hd(3, null, yk3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = yk3Var.H;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle j = sw6.j(0, "step");
            Boolean bool = yk3Var.H.has_username;
            if (bool != null) {
                j.putBoolean("forcePublic", bool.booleanValue());
            }
            ui1 ui1Var = new ui1(j);
            ui1Var.v0 = new p((Object) yk3Var, (Object) ui1Var, (Object) hdVar, (byte) 8);
            yk3Var.presentFragment(ui1Var);
            return;
        }
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = yk3Var.H.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{yk3Var.getUserConfig().e()} : new long[]{yk3Var.getUserConfig().e(), yk3Var.I});
            Boolean bool3 = yk3Var.H.forum;
            bundle.putInt("chatType", (bool3 == null || !bool3.booleanValue()) ? 4 : 5);
            bundle.putBoolean("canToggleTopics", false);
            yf5 yf5Var = new yf5(bundle);
            yf5Var.Z = new vj3(yk3Var, hdVar);
            yk3Var.presentFragment(yf5Var);
        }
    }

    @Override // jl3
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.d0).currentAccount;
        fg7.s1(i).G3(null, user, null, 0, null, false, false);
    }

    @Override // jl3
    public final boolean O() {
        return this.d0.T0 == 0;
    }

    @Override // jl3, bc9
    public final void f() {
        b();
        int i = xk3.M;
        try {
            super.f();
        } catch (Exception e) {
            ae4.g(e, true);
        }
        yk3 yk3Var = this.d0;
        if (yk3Var.T0 == 15) {
            yk3Var.k0.setVisibility(this.V ? 8 : 0);
        }
    }

    @Override // jl3, pg3
    public final void o(tg3 tg3Var) {
        int i;
        if (tg3Var.getMessage() != null) {
            yk3 yk3Var = this.d0;
            v3c v3cVar = yk3Var.getMessagesController().h4;
            long j = -tg3Var.getDialogId();
            i = ((e) yk3Var).currentAccount;
            TLRPC.TL_forumTopic f = v3cVar.f(j, a87.b2(i, tg3Var.getMessage().k, true, false));
            if (f != null) {
                if (yk3Var.n2) {
                    yk3Var.j3(tg3Var.getDialogId(), f.id, false, null);
                } else {
                    rq4.n(yk3Var, -tg3Var.getDialogId(), f, 0);
                }
            }
        }
    }

    @Override // jl3, pg3
    public final void w(tg3 tg3Var) {
        xk3 xk3Var = this.c0;
        xk3Var.a.getClass();
        this.d0.C4(tg3Var, RecyclerView.S(tg3Var), 0.0f, xk3Var.d);
    }
}
