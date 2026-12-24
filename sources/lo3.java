// default package

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lo3 extends rq3 {
    public final /* synthetic */ fq3 f0;
    public final /* synthetic */ gq3 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo3(gq3 gq3Var, gq3 gq3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, fq3 fq3Var) {
        super(gq3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.g0 = gq3Var;
        this.f0 = fq3Var;
    }

    @Override // rq3
    public final void K() {
        this.g0.presentFragment(new du());
    }

    @Override // rq3
    public final void L() {
        gq3 gq3Var = this.g0;
        ef efVar = new ef(3, null, gq3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = gq3Var.K;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle i = dg9.i(0, "step");
            Boolean bool = gq3Var.K.has_username;
            if (bool != null) {
                i.putBoolean("forcePublic", bool.booleanValue());
            }
            ll1 ll1Var = new ll1(i);
            ll1Var.x0 = new o((Object) gq3Var, (Object) ll1Var, (Object) efVar, (byte) 8);
            gq3Var.presentFragment(ll1Var);
            return;
        }
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = gq3Var.K.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{gq3Var.getUserConfig().e()} : new long[]{gq3Var.getUserConfig().e(), gq3Var.L});
            Boolean bool3 = gq3Var.K.forum;
            bundle.putInt("chatType", (bool3 == null || !bool3.booleanValue()) ? 4 : 5);
            bundle.putBoolean("canToggleTopics", false);
            jp5 jp5Var = new jp5(bundle);
            jp5Var.a0 = new dp3(gq3Var, efVar);
            gq3Var.presentFragment(jp5Var);
        }
    }

    @Override // rq3
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.g0).currentAccount;
        pq7.v1(i).L3(null, user, null, 0, null, false, false);
    }

    @Override // rq3
    public final boolean O() {
        return this.g0.W0 == 0;
    }

    @Override // rq3, zo9
    public final void f() {
        b();
        int i = fq3.P;
        try {
            super.f();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        gq3 gq3Var = this.g0;
        if (gq3Var.W0 == 15) {
            gq3Var.n0.setVisibility(this.Y ? 8 : 0);
        }
    }

    @Override // rq3, yl3
    public final void o(cm3 cm3Var) {
        int i;
        if (cm3Var.getMessage() != null) {
            gq3 gq3Var = this.g0;
            qjc qjcVar = gq3Var.getMessagesController().m4;
            long j = -cm3Var.getDialogId();
            i = ((e) gq3Var).currentAccount;
            TLRPC.TL_forumTopic g = qjcVar.g(j, fi7.i2(i, cm3Var.getMessage().k, true, false));
            if (g != null) {
                if (gq3Var.q2) {
                    gq3Var.r3(cm3Var.getDialogId(), g.id, false, null);
                } else {
                    px4.m(gq3Var, -cm3Var.getDialogId(), g, 0);
                }
            }
        }
    }

    @Override // rq3, yl3
    public final void v(cm3 cm3Var) {
        fq3 fq3Var = this.f0;
        fq3Var.a.getClass();
        this.g0.L4(cm3Var, RecyclerView.U(cm3Var), 0.0f, fq3Var.d);
    }
}
