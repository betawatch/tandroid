// default package

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class sk3 extends ym3 {
    public final /* synthetic */ mm3 c0;
    public final /* synthetic */ nm3 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk3(nm3 nm3Var, nm3 nm3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, mm3 mm3Var) {
        super(nm3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.d0 = nm3Var;
        this.c0 = mm3Var;
    }

    @Override // ym3
    public final void K() {
        this.d0.presentFragment(new bt());
    }

    @Override // ym3
    public final void L() {
        nm3 nm3Var = this.d0;
        de deVar = new de(3, null, nm3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = nm3Var.H;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle j = a37.j(0, "step");
            Boolean bool = nm3Var.H.has_username;
            if (bool != null) {
                j.putBoolean("forcePublic", bool.booleanValue());
            }
            sj1 sj1Var = new sj1(j);
            sj1Var.u0 = new p((Object) nm3Var, (Object) sj1Var, (Object) deVar, (byte) 8);
            nm3Var.presentFragment(sj1Var);
            return;
        }
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = nm3Var.H.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{nm3Var.getUserConfig().e()} : new long[]{nm3Var.getUserConfig().e(), nm3Var.I});
            Boolean bool3 = nm3Var.H.forum;
            bundle.putInt("chatType", (bool3 == null || !bool3.booleanValue()) ? 4 : 5);
            bundle.putBoolean("canToggleTopics", false);
            ej5 ej5Var = new ej5(bundle);
            ej5Var.X = new kl3(nm3Var, deVar);
            nm3Var.presentFragment(ej5Var);
        }
    }

    @Override // ym3
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.d0).currentAccount;
        ij7.s1(i).H3(null, user, null, 0, null, false, false);
    }

    @Override // ym3
    public final boolean O() {
        return this.d0.T0 == 0;
    }

    @Override // ym3, fg9
    public final void f() {
        b();
        int i = mm3.M;
        try {
            super.f();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        nm3 nm3Var = this.d0;
        if (nm3Var.T0 == 15) {
            nm3Var.k0.setVisibility(this.V ? 8 : 0);
        }
    }

    @Override // ym3, fi3
    public final void o(ji3 ji3Var) {
        int i;
        if (ji3Var.getMessage() != null) {
            nm3 nm3Var = this.d0;
            s8c s8cVar = nm3Var.getMessagesController().j4;
            long j = -ji3Var.getDialogId();
            i = ((e) nm3Var).currentAccount;
            TLRPC.TL_forumTopic f = s8cVar.f(j, xa7.c2(i, ji3Var.getMessage().k, true, false));
            if (f != null) {
                if (nm3Var.n2) {
                    nm3Var.k3(ji3Var.getDialogId(), f.id, false, null);
                } else {
                    ms4.m(nm3Var, -ji3Var.getDialogId(), f, 0);
                }
            }
        }
    }

    @Override // ym3, fi3
    public final void v(ji3 ji3Var) {
        mm3 mm3Var = this.c0;
        mm3Var.a.getClass();
        this.d0.E4(ji3Var, RecyclerView.T(ji3Var), 0.0f, mm3Var.d);
    }
}
