// default package

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ck3 extends im3 {
    public final /* synthetic */ wl3 c0;
    public final /* synthetic */ xl3 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck3(xl3 xl3Var, xl3 xl3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, wl3 wl3Var) {
        super(xl3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.d0 = xl3Var;
        this.c0 = wl3Var;
    }

    @Override // im3
    public final void K() {
        this.d0.presentFragment(new us());
    }

    @Override // im3
    public final void L() {
        xl3 xl3Var = this.d0;
        wd wdVar = new wd(3, null, xl3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = xl3Var.H;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle j = ez6.j(0, "step");
            Boolean bool = xl3Var.H.has_username;
            if (bool != null) {
                j.putBoolean("forcePublic", bool.booleanValue());
            }
            nj1 nj1Var = new nj1(j);
            nj1Var.v0 = new p((Object) xl3Var, (Object) nj1Var, (Object) wdVar, (byte) 8);
            xl3Var.presentFragment(nj1Var);
            return;
        }
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = xl3Var.H.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{xl3Var.getUserConfig().e()} : new long[]{xl3Var.getUserConfig().e(), xl3Var.I});
            Boolean bool3 = xl3Var.H.forum;
            bundle.putInt("chatType", (bool3 == null || !bool3.booleanValue()) ? 4 : 5);
            bundle.putBoolean("canToggleTopics", false);
            gh5 gh5Var = new gh5(bundle);
            gh5Var.Z = new uk3(xl3Var, wdVar);
            xl3Var.presentFragment(gh5Var);
        }
    }

    @Override // im3
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.d0).currentAccount;
        qh7.s1(i).H3(null, user, null, 0, null, false, false);
    }

    @Override // im3
    public final boolean O() {
        return this.d0.T0 == 0;
    }

    @Override // im3, ie9
    public final void f() {
        b();
        int i = wl3.M;
        try {
            super.f();
        } catch (Exception e) {
            if4.g(e, true);
        }
        xl3 xl3Var = this.d0;
        if (xl3Var.T0 == 15) {
            xl3Var.k0.setVisibility(this.V ? 8 : 0);
        }
    }

    @Override // im3, oh3
    public final void o(sh3 sh3Var) {
        int i;
        if (sh3Var.getMessage() != null) {
            xl3 xl3Var = this.d0;
            l6c l6cVar = xl3Var.getMessagesController().j4;
            long j = -sh3Var.getDialogId();
            i = ((e) xl3Var).currentAccount;
            TLRPC.TL_forumTopic f = l6cVar.f(j, k97.c2(i, sh3Var.getMessage().k, true, false));
            if (f != null) {
                if (xl3Var.n2) {
                    xl3Var.j3(sh3Var.getDialogId(), f.id, false, null);
                } else {
                    vr4.n(xl3Var, -sh3Var.getDialogId(), f, 0);
                }
            }
        }
    }

    @Override // im3, oh3
    public final void w(sh3 sh3Var) {
        wl3 wl3Var = this.c0;
        wl3Var.a.getClass();
        this.d0.D4(sh3Var, RecyclerView.S(sh3Var), 0.0f, wl3Var.d);
    }
}
