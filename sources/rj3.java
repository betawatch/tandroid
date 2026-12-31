// default package

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rj3 extends ul3 {
    public final /* synthetic */ il3 f0;
    public final /* synthetic */ jl3 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj3(jl3 jl3Var, jl3 jl3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, il3 il3Var) {
        super(jl3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.g0 = jl3Var;
        this.f0 = il3Var;
    }

    @Override // ul3
    public final void K() {
        this.g0.presentFragment(new pt());
    }

    @Override // ul3
    public final void L() {
        jl3 jl3Var = this.g0;
        bf bfVar = new bf(3, null, jl3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = jl3Var.K;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle h = dd8.h(0, "step");
            Boolean bool = jl3Var.K.has_username;
            if (bool != null) {
                h.putBoolean("forcePublic", bool.booleanValue());
            }
            ej1 ej1Var = new ej1(h);
            ej1Var.x0 = new p((Object) jl3Var, (Object) ej1Var, (Object) bfVar, (byte) 8);
            jl3Var.presentFragment(ej1Var);
            return;
        }
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = jl3Var.K.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{jl3Var.getUserConfig().e()} : new long[]{jl3Var.getUserConfig().e(), jl3Var.L});
            Boolean bool3 = jl3Var.K.forum;
            bundle.putInt("chatType", (bool3 == null || !bool3.booleanValue()) ? 4 : 5);
            bundle.putBoolean("canToggleTopics", false);
            qg5 qg5Var = new qg5(bundle);
            qg5Var.a0 = new jk3(jl3Var, bfVar);
            jl3Var.presentFragment(qg5Var);
        }
    }

    @Override // ul3
    public final void M(s8d s8dVar) {
        int i;
        i = ((e) this.g0).currentAccount;
        gg7.w1(i).L3(null, s8dVar, null, 0, null, false, false);
    }

    @Override // ul3
    public final boolean O() {
        return this.g0.W0 == 0;
    }

    @Override // ul3, vb9
    public final void f() {
        b();
        int i = il3.P;
        try {
            super.f();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        jl3 jl3Var = this.g0;
        if (jl3Var.W0 == 15) {
            jl3Var.n0.setVisibility(this.Y ? 8 : 0);
        }
    }

    @Override // ul3, dh3
    public final void o(hh3 hh3Var) {
        int i;
        if (hh3Var.getMessage() != null) {
            jl3 jl3Var = this.g0;
            r5f r5fVar = jl3Var.getMessagesController().m4;
            long j = -hh3Var.getDialogId();
            i = ((e) jl3Var).currentAccount;
            fyb g = r5fVar.g(j, z77.j2(i, hh3Var.getMessage().k, true, false));
            if (g != null) {
                if (jl3Var.q2) {
                    jl3Var.r3(hh3Var.getDialogId(), g.id, false, null);
                } else {
                    xq4.m(jl3Var, -hh3Var.getDialogId(), g, 0);
                }
            }
        }
    }

    @Override // ul3, dh3
    public final void v(hh3 hh3Var) {
        il3 il3Var = this.f0;
        il3Var.a.getClass();
        this.g0.L4(hh3Var, RecyclerView.U(hh3Var), 0.0f, il3Var.d);
    }
}
