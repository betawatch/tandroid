// default package

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jo3 extends pq3 {
    public final /* synthetic */ dq3 f0;
    public final /* synthetic */ eq3 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo3(eq3 eq3Var, eq3 eq3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, dq3 dq3Var) {
        super(eq3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.g0 = eq3Var;
        this.f0 = dq3Var;
    }

    @Override // pq3
    public final void K() {
        this.g0.presentFragment(new du());
    }

    @Override // pq3
    public final void L() {
        eq3 eq3Var = this.g0;
        ef efVar = new ef(3, null, eq3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = eq3Var.K;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle i = hd9.i(0, "step");
            Boolean bool = eq3Var.K.has_username;
            if (bool != null) {
                i.putBoolean("forcePublic", bool.booleanValue());
            }
            jl1 jl1Var = new jl1(i);
            jl1Var.x0 = new o((Object) eq3Var, (Object) jl1Var, (Object) efVar, (byte) 8);
            eq3Var.presentFragment(jl1Var);
            return;
        }
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = eq3Var.K.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{eq3Var.getUserConfig().e()} : new long[]{eq3Var.getUserConfig().e(), eq3Var.L});
            Boolean bool3 = eq3Var.K.forum;
            bundle.putInt("chatType", (bool3 == null || !bool3.booleanValue()) ? 4 : 5);
            bundle.putBoolean("canToggleTopics", false);
            fp5 fp5Var = new fp5(bundle);
            fp5Var.a0 = new bp3(eq3Var, efVar);
            eq3Var.presentFragment(fp5Var);
        }
    }

    @Override // pq3
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.g0).currentAccount;
        cq7.w1(i).M3(null, user, null, 0, null, false, false);
    }

    @Override // pq3
    public final boolean O() {
        return this.g0.W0 == 0;
    }

    @Override // pq3, zn9
    public final void f() {
        b();
        int i = dq3.P;
        try {
            super.f();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        eq3 eq3Var = this.g0;
        if (eq3Var.W0 == 15) {
            eq3Var.n0.setVisibility(this.Y ? 8 : 0);
        }
    }

    @Override // pq3, wl3
    public final void o(am3 am3Var) {
        int i;
        if (am3Var.getMessage() != null) {
            eq3 eq3Var = this.g0;
            gic gicVar = eq3Var.getMessagesController().m4;
            long j = -am3Var.getDialogId();
            i = ((e) eq3Var).currentAccount;
            TLRPC.TL_forumTopic g = gicVar.g(j, qh7.i2(i, am3Var.getMessage().k, true, false));
            if (g != null) {
                if (eq3Var.q2) {
                    eq3Var.r3(am3Var.getDialogId(), g.id, false, null);
                } else {
                    nx4.m(eq3Var, -am3Var.getDialogId(), g, 0);
                }
            }
        }
    }

    @Override // pq3, wl3
    public final void v(am3 am3Var) {
        dq3 dq3Var = this.f0;
        dq3Var.a.getClass();
        this.g0.L4(am3Var, RecyclerView.U(am3Var), 0.0f, dq3Var.d);
    }
}
