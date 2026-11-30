// default package

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ki3 extends rk3 {
    public final /* synthetic */ fk3 c0;
    public final /* synthetic */ gk3 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki3(gk3 gk3Var, gk3 gk3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, fk3 fk3Var) {
        super(gk3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.d0 = gk3Var;
        this.c0 = fk3Var;
    }

    @Override // rk3
    public final void K() {
        this.d0.presentFragment(new cs());
    }

    @Override // rk3
    public final void L() {
        gk3 gk3Var = this.d0;
        id idVar = new id(3, null, gk3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = gk3Var.H;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle j = uv6.j(0, "step");
            Boolean bool = gk3Var.H.has_username;
            if (bool != null) {
                j.putBoolean("forcePublic", bool.booleanValue());
            }
            ii1 ii1Var = new ii1(j);
            ii1Var.v0 = new p((Object) gk3Var, (Object) ii1Var, (Object) idVar, (byte) 8);
            gk3Var.presentFragment(ii1Var);
            return;
        }
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = gk3Var.H.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{gk3Var.getUserConfig().e()} : new long[]{gk3Var.getUserConfig().e(), gk3Var.I});
            Boolean bool3 = gk3Var.H.forum;
            bundle.putInt("chatType", (bool3 == null || !bool3.booleanValue()) ? 4 : 5);
            bundle.putBoolean("canToggleTopics", false);
            ze5 ze5Var = new ze5(bundle);
            ze5Var.Z = new cj3(gk3Var, idVar);
            gk3Var.presentFragment(ze5Var);
        }
    }

    @Override // rk3
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.d0).currentAccount;
        ef7.s1(i).G3(null, user, null, 0, null, false, false);
    }

    @Override // rk3
    public final boolean O() {
        return this.d0.T0 == 0;
    }

    @Override // rk3, xa9
    public final void f() {
        b();
        int i = fk3.M;
        try {
            super.f();
        } catch (Exception e) {
            ed4.g(e, true);
        }
        gk3 gk3Var = this.d0;
        if (gk3Var.T0 == 15) {
            gk3Var.k0.setVisibility(this.V ? 8 : 0);
        }
    }

    @Override // rk3, wf3
    public final void o(ag3 ag3Var) {
        int i;
        if (ag3Var.getMessage() != null) {
            gk3 gk3Var = this.d0;
            p2c p2cVar = gk3Var.getMessagesController().h4;
            long j = -ag3Var.getDialogId();
            i = ((e) gk3Var).currentAccount;
            TLRPC.TL_forumTopic f = p2cVar.f(j, a77.b2(i, ag3Var.getMessage().k, true, false));
            if (f != null) {
                if (gk3Var.n2) {
                    gk3Var.j3(ag3Var.getDialogId(), f.id, false, null);
                } else {
                    up4.n(gk3Var, -ag3Var.getDialogId(), f, 0);
                }
            }
        }
    }

    @Override // rk3, wf3
    public final void v(ag3 ag3Var) {
        fk3 fk3Var = this.c0;
        fk3Var.a.getClass();
        this.d0.C4(ag3Var, RecyclerView.S(ag3Var), 0.0f, fk3Var.d);
    }
}
