// default package

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hl3 extends ln3 {
    public final /* synthetic */ zm3 f0;
    public final /* synthetic */ an3 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hl3(an3 an3Var, an3 an3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, zm3 zm3Var) {
        super(an3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.g0 = an3Var;
        this.f0 = zm3Var;
    }

    @Override // ln3
    public final void K() {
        this.g0.presentFragment(new nt());
    }

    @Override // ln3
    public final void L() {
        an3 an3Var = this.g0;
        ze zeVar = new ze(3, null, an3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = an3Var.K;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle i = y69.i(0, "step");
            Boolean bool = an3Var.K.has_username;
            if (bool != null) {
                i.putBoolean("forcePublic", bool.booleanValue());
            }
            vj1 vj1Var = new vj1(i);
            vj1Var.x0 = new p((Object) an3Var, (Object) vj1Var, (Object) zeVar, (byte) 8);
            an3Var.presentFragment(vj1Var);
            return;
        }
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = an3Var.K.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{an3Var.getUserConfig().e()} : new long[]{an3Var.getUserConfig().e(), an3Var.L});
            Boolean bool3 = an3Var.K.forum;
            bundle.putInt("chatType", (bool3 == null || !bool3.booleanValue()) ? 4 : 5);
            bundle.putBoolean("canToggleTopics", false);
            pj5 pj5Var = new pj5(bundle);
            pj5Var.a0 = new zl3(an3Var, zeVar);
            an3Var.presentFragment(pj5Var);
        }
    }

    @Override // ln3
    public final void M(k2d k2dVar) {
        int i;
        i = ((e) this.g0).currentAccount;
        mk7.w1(i).L3(null, k2dVar, null, 0, null, false, false);
    }

    @Override // ln3
    public final boolean O() {
        return this.g0.W0 == 0;
    }

    @Override // ln3, gh9
    public final void f() {
        b();
        int i = zm3.P;
        try {
            super.f();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        an3 an3Var = this.g0;
        if (an3Var.W0 == 15) {
            an3Var.n0.setVisibility(this.Y ? 8 : 0);
        }
    }

    @Override // ln3, ui3
    public final void o(yi3 yi3Var) {
        int i;
        if (yi3Var.getMessage() != null) {
            an3 an3Var = this.g0;
            wwe wweVar = an3Var.getMessagesController().m4;
            long j = -yi3Var.getDialogId();
            i = ((e) an3Var).currentAccount;
            TLRPC.TL_forumTopic g = wweVar.g(j, dc7.j2(i, yi3Var.getMessage().k, true, false));
            if (g != null) {
                if (an3Var.q2) {
                    an3Var.r3(yi3Var.getDialogId(), g.id, false, null);
                } else {
                    lt4.m(an3Var, -yi3Var.getDialogId(), g, 0);
                }
            }
        }
    }

    @Override // ln3, ui3
    public final void v(yi3 yi3Var) {
        zm3 zm3Var = this.f0;
        zm3Var.a.getClass();
        this.g0.L4(yi3Var, RecyclerView.U(yi3Var), 0.0f, zm3Var.d);
    }
}
