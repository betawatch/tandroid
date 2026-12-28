// default package

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gl3 extends kn3 {
    public final /* synthetic */ ym3 f0;
    public final /* synthetic */ zm3 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl3(zm3 zm3Var, zm3 zm3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, ym3 ym3Var) {
        super(zm3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.g0 = zm3Var;
        this.f0 = ym3Var;
    }

    @Override // kn3
    public final void K() {
        this.g0.presentFragment(new nt());
    }

    @Override // kn3
    public final void L() {
        zm3 zm3Var = this.g0;
        ze zeVar = new ze(3, null, zm3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = zm3Var.K;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle i = g59.i(0, "step");
            Boolean bool = zm3Var.K.has_username;
            if (bool != null) {
                i.putBoolean("forcePublic", bool.booleanValue());
            }
            uj1 uj1Var = new uj1(i);
            uj1Var.x0 = new p((Object) zm3Var, (Object) uj1Var, (Object) zeVar, (byte) 8);
            zm3Var.presentFragment(uj1Var);
            return;
        }
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = zm3Var.K.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{zm3Var.getUserConfig().e()} : new long[]{zm3Var.getUserConfig().e(), zm3Var.L});
            Boolean bool3 = zm3Var.K.forum;
            bundle.putInt("chatType", (bool3 == null || !bool3.booleanValue()) ? 4 : 5);
            bundle.putBoolean("canToggleTopics", false);
            nj5 nj5Var = new nj5(bundle);
            nj5Var.a0 = new yl3(zm3Var, zeVar);
            zm3Var.presentFragment(nj5Var);
        }
    }

    @Override // kn3
    public final void M(qzc qzcVar) {
        int i;
        i = ((e) this.g0).currentAccount;
        gj7.w1(i).N3(null, qzcVar, null, 0, null, false, false);
    }

    @Override // kn3
    public final boolean O() {
        return this.g0.W0 == 0;
    }

    @Override // kn3, of9
    public final void f() {
        b();
        int i = ym3.P;
        try {
            super.f();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        zm3 zm3Var = this.g0;
        if (zm3Var.W0 == 15) {
            zm3Var.n0.setVisibility(this.Y ? 8 : 0);
        }
    }

    @Override // kn3, ti3
    public final void o(xi3 xi3Var) {
        int i;
        if (xi3Var.getMessage() != null) {
            zm3 zm3Var = this.g0;
            tte tteVar = zm3Var.getMessagesController().m4;
            long j = -xi3Var.getDialogId();
            i = ((e) zm3Var).currentAccount;
            TLRPC.TL_forumTopic g = tteVar.g(j, xa7.j2(i, xi3Var.getMessage().k, true, false));
            if (g != null) {
                if (zm3Var.q2) {
                    zm3Var.r3(xi3Var.getDialogId(), g.id, false, null);
                } else {
                    kt4.m(zm3Var, -xi3Var.getDialogId(), g, 0);
                }
            }
        }
    }

    @Override // kn3, ti3
    public final void v(xi3 xi3Var) {
        ym3 ym3Var = this.f0;
        ym3Var.a.getClass();
        this.g0.L4(xi3Var, RecyclerView.U(xi3Var), 0.0f, ym3Var.d);
    }
}
