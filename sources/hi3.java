// default package

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class hi3 extends pk3 {
    public final /* synthetic */ ck3 c0;
    public final /* synthetic */ dk3 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi3(dk3 dk3Var, dk3 dk3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, ck3 ck3Var) {
        super(dk3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.d0 = dk3Var;
        this.c0 = ck3Var;
    }

    @Override // pk3
    public final void K() {
        this.d0.presentFragment(new cs());
    }

    @Override // pk3
    public final void L() {
        dk3 dk3Var = this.d0;
        hd hdVar = new hd(3, null, dk3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = dk3Var.H;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle j = uv6.j(0, "step");
            Boolean bool = dk3Var.H.has_username;
            if (bool != null) {
                j.putBoolean("forcePublic", bool.booleanValue());
            }
            ii1 ii1Var = new ii1(j);
            ii1Var.v0 = new p((Object) dk3Var, (Object) ii1Var, (Object) hdVar, (byte) 8);
            dk3Var.presentFragment(ii1Var);
            return;
        }
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = dk3Var.H.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{dk3Var.getUserConfig().e()} : new long[]{dk3Var.getUserConfig().e(), dk3Var.I});
            Boolean bool3 = dk3Var.H.forum;
            bundle.putInt("chatType", (bool3 == null || !bool3.booleanValue()) ? 4 : 5);
            bundle.putBoolean("canToggleTopics", false);
            vd5 vd5Var = new vd5(bundle);
            vd5Var.Z = new zi3(dk3Var, hdVar);
            dk3Var.presentFragment(vd5Var);
        }
    }

    @Override // pk3
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.d0).currentAccount;
        ce7.s1(i).G3(null, user, null, 0, null, false, false);
    }

    @Override // pk3
    public final boolean O() {
        return this.d0.T0 == 0;
    }

    @Override // pk3, r99
    public final void f() {
        b();
        int i = ck3.M;
        try {
            super.f();
        } catch (Exception e) {
            yc4.g(e, true);
        }
        dk3 dk3Var = this.d0;
        if (dk3Var.T0 == 15) {
            dk3Var.k0.setVisibility(this.V ? 8 : 0);
        }
    }

    @Override // pk3, tf3
    public final void o(xf3 xf3Var) {
        int i;
        if (xf3Var.getMessage() != null) {
            dk3 dk3Var = this.d0;
            h1c h1cVar = dk3Var.getMessagesController().h4;
            long j = -xf3Var.getDialogId();
            i = ((e) dk3Var).currentAccount;
            TLRPC.TL_forumTopic f = h1cVar.f(j, y57.b2(i, xf3Var.getMessage().k, true, false));
            if (f != null) {
                if (dk3Var.n2) {
                    dk3Var.j3(xf3Var.getDialogId(), f.id, false, null);
                } else {
                    pp4.n(dk3Var, -xf3Var.getDialogId(), f, 0);
                }
            }
        }
    }

    @Override // pk3, tf3
    public final void w(xf3 xf3Var) {
        ck3 ck3Var = this.c0;
        ck3Var.a.getClass();
        this.d0.C4(xf3Var, RecyclerView.S(xf3Var), 0.0f, ck3Var.d);
    }
}
