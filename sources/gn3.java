// default package

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gn3 extends mp3 {
    public final /* synthetic */ ap3 f0;
    public final /* synthetic */ bp3 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gn3(bp3 bp3Var, bp3 bp3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, ap3 ap3Var) {
        super(bp3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.g0 = bp3Var;
        this.f0 = ap3Var;
    }

    @Override // mp3
    public final void K() {
        this.g0.presentFragment(new ct());
    }

    @Override // mp3
    public final void L() {
        bp3 bp3Var = this.g0;
        ee eeVar = new ee(3, null, bp3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = bp3Var.K;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle j = le9.j(0, "step");
            Boolean bool = bp3Var.K.has_username;
            if (bool != null) {
                j.putBoolean("forcePublic", bool.booleanValue());
            }
            mk1 mk1Var = new mk1(j);
            mk1Var.x0 = new o((Object) bp3Var, (Object) mk1Var, (Object) eeVar, (byte) 8);
            bp3Var.presentFragment(mk1Var);
            return;
        }
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = bp3Var.K.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{bp3Var.getUserConfig().e()} : new long[]{bp3Var.getUserConfig().e(), bp3Var.L});
            Boolean bool3 = bp3Var.K.forum;
            bundle.putInt("chatType", (bool3 == null || !bool3.booleanValue()) ? 4 : 5);
            bundle.putBoolean("canToggleTopics", false);
            co5 co5Var = new co5(bundle);
            co5Var.a0 = new yn3(bp3Var, eeVar);
            bp3Var.presentFragment(co5Var);
        }
    }

    @Override // mp3
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.g0).currentAccount;
        ep7.s1(i).H3(null, user, null, 0, null, false, false);
    }

    @Override // mp3
    public final boolean O() {
        return this.g0.W0 == 0;
    }

    @Override // mp3, gn9
    public final void f() {
        b();
        int i = ap3.P;
        try {
            super.f();
        } catch (Exception e) {
            pj4.g(e, true);
        }
        bp3 bp3Var = this.g0;
        if (bp3Var.W0 == 15) {
            bp3Var.n0.setVisibility(this.Y ? 8 : 0);
        }
    }

    @Override // mp3, uk3
    public final void o(yk3 yk3Var) {
        int i;
        if (yk3Var.getMessage() != null) {
            bp3 bp3Var = this.g0;
            khc khcVar = bp3Var.getMessagesController().m4;
            long j = -yk3Var.getDialogId();
            i = ((e) bp3Var).currentAccount;
            TLRPC.TL_forumTopic f = khcVar.f(j, ug7.e2(i, yk3Var.getMessage().k, true, false));
            if (f != null) {
                if (bp3Var.q2) {
                    bp3Var.r3(yk3Var.getDialogId(), f.id, false, null);
                } else {
                    lw4.m(bp3Var, -yk3Var.getDialogId(), f, 0);
                }
            }
        }
    }

    @Override // mp3, uk3
    public final void v(yk3 yk3Var) {
        ap3 ap3Var = this.f0;
        ap3Var.a.getClass();
        this.g0.L4(yk3Var, RecyclerView.U(yk3Var), 0.0f, ap3Var.d);
    }
}
