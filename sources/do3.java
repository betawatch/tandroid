// default package

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class do3 extends jq3 {
    public final /* synthetic */ xp3 f0;
    public final /* synthetic */ yp3 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public do3(yp3 yp3Var, yp3 yp3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, xp3 xp3Var) {
        super(yp3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.g0 = yp3Var;
        this.f0 = xp3Var;
    }

    @Override // jq3
    public final void K() {
        this.g0.presentFragment(new bu());
    }

    @Override // jq3
    public final void L() {
        yp3 yp3Var = this.g0;
        df dfVar = new df(3, null, yp3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = yp3Var.K;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle i = dd9.i(0, "step");
            Boolean bool = yp3Var.K.has_username;
            if (bool != null) {
                i.putBoolean("forcePublic", bool.booleanValue());
            }
            el1 el1Var = new el1(i);
            el1Var.x0 = new o((Object) yp3Var, (Object) el1Var, (Object) dfVar, (byte) 8);
            yp3Var.presentFragment(el1Var);
            return;
        }
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = yp3Var.K.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{yp3Var.getUserConfig().e()} : new long[]{yp3Var.getUserConfig().e(), yp3Var.L});
            Boolean bool3 = yp3Var.K.forum;
            bundle.putInt("chatType", (bool3 == null || !bool3.booleanValue()) ? 4 : 5);
            bundle.putBoolean("canToggleTopics", false);
            yo5 yo5Var = new yo5(bundle);
            yo5Var.a0 = new vo3(yp3Var, dfVar);
            yp3Var.presentFragment(yo5Var);
        }
    }

    @Override // jq3
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.g0).currentAccount;
        wp7.w1(i).N3(null, user, null, 0, null, false, false);
    }

    @Override // jq3
    public final boolean O() {
        return this.g0.W0 == 0;
    }

    @Override // jq3, un9
    public final void f() {
        b();
        int i = xp3.P;
        try {
            super.f();
        } catch (Exception e) {
            lk4.g(e, true);
        }
        yp3 yp3Var = this.g0;
        if (yp3Var.W0 == 15) {
            yp3Var.n0.setVisibility(this.Y ? 8 : 0);
        }
    }

    @Override // jq3, ql3
    public final void o(ul3 ul3Var) {
        int i;
        if (ul3Var.getMessage() != null) {
            yp3 yp3Var = this.g0;
            h1e h1eVar = yp3Var.getMessagesController().m4;
            long j = -ul3Var.getDialogId();
            i = ((e) yp3Var).currentAccount;
            TLRPC.TL_forumTopic g = h1eVar.g(j, hh7.i2(i, ul3Var.getMessage().k, true, false));
            if (g != null) {
                if (yp3Var.q2) {
                    yp3Var.r3(ul3Var.getDialogId(), g.id, false, null);
                } else {
                    ix4.m(yp3Var, -ul3Var.getDialogId(), g, 0);
                }
            }
        }
    }

    @Override // jq3, ql3
    public final void v(ul3 ul3Var) {
        xp3 xp3Var = this.f0;
        xp3Var.a.getClass();
        this.g0.L4(ul3Var, RecyclerView.U(ul3Var), 0.0f, xp3Var.d);
    }
}
