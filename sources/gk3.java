// default package

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gk3 extends mm3 {
    public final /* synthetic */ am3 c0;
    public final /* synthetic */ bm3 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gk3(bm3 bm3Var, bm3 bm3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, am3 am3Var) {
        super(bm3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.d0 = bm3Var;
        this.c0 = am3Var;
    }

    @Override // mm3
    public final void K() {
        this.d0.presentFragment(new at());
    }

    @Override // mm3
    public final void L() {
        bm3 bm3Var = this.d0;
        de deVar = new de(3, null, bm3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = bm3Var.H;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle j = j07.j(0, "step");
            Boolean bool = bm3Var.H.has_username;
            if (bool != null) {
                j.putBoolean("forcePublic", bool.booleanValue());
            }
            rj1 rj1Var = new rj1(j);
            rj1Var.v0 = new p((Object) bm3Var, (Object) rj1Var, (Object) deVar, (byte) 8);
            bm3Var.presentFragment(rj1Var);
            return;
        }
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = bm3Var.H.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{bm3Var.getUserConfig().e()} : new long[]{bm3Var.getUserConfig().e(), bm3Var.I});
            Boolean bool3 = bm3Var.H.forum;
            bundle.putInt("chatType", (bool3 == null || !bool3.booleanValue()) ? 4 : 5);
            bundle.putBoolean("canToggleTopics", false);
            ki5 ki5Var = new ki5(bundle);
            ki5Var.Z = new yk3(bm3Var, deVar);
            bm3Var.presentFragment(ki5Var);
        }
    }

    @Override // mm3
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.d0).currentAccount;
        xi7.s1(i).H3(null, user, null, 0, null, false, false);
    }

    @Override // mm3
    public final boolean O() {
        return this.d0.T0 == 0;
    }

    @Override // mm3, mf9
    public final void f() {
        b();
        int i = am3.M;
        try {
            super.f();
        } catch (Exception e) {
            mf4.g(e, true);
        }
        bm3 bm3Var = this.d0;
        if (bm3Var.T0 == 15) {
            bm3Var.k0.setVisibility(this.V ? 8 : 0);
        }
    }

    @Override // mm3, uh3
    public final void o(yh3 yh3Var) {
        int i;
        if (yh3Var.getMessage() != null) {
            bm3 bm3Var = this.d0;
            f7c f7cVar = bm3Var.getMessagesController().j4;
            long j = -yh3Var.getDialogId();
            i = ((e) bm3Var).currentAccount;
            TLRPC.TL_forumTopic f = f7cVar.f(j, pa7.c2(i, yh3Var.getMessage().k, true, false));
            if (f != null) {
                if (bm3Var.n2) {
                    bm3Var.j3(yh3Var.getDialogId(), f.id, false, null);
                } else {
                    bs4.n(bm3Var, -yh3Var.getDialogId(), f, 0);
                }
            }
        }
    }

    @Override // mm3, uh3
    public final void w(yh3 yh3Var) {
        am3 am3Var = this.c0;
        am3Var.a.getClass();
        this.d0.D4(yh3Var, RecyclerView.S(yh3Var), 0.0f, am3Var.d);
    }
}
