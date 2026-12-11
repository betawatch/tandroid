// default package

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fk3 extends lm3 {
    public final /* synthetic */ zl3 c0;
    public final /* synthetic */ am3 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk3(am3 am3Var, am3 am3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType, zl3 zl3Var) {
        super(am3Var2, context, i, i2, z, arrayList, i3, requestPeerType);
        this.d0 = am3Var;
        this.c0 = zl3Var;
    }

    @Override // lm3
    public final void K() {
        this.d0.presentFragment(new at());
    }

    @Override // lm3
    public final void L() {
        am3 am3Var = this.d0;
        ce ceVar = new ce(3, null, am3Var.getParentActivity());
        TLRPC.RequestPeerType requestPeerType = am3Var.H;
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
            Bundle j = xz6.j(0, "step");
            Boolean bool = am3Var.H.has_username;
            if (bool != null) {
                j.putBoolean("forcePublic", bool.booleanValue());
            }
            pj1 pj1Var = new pj1(j);
            pj1Var.u0 = new p((Object) am3Var, (Object) pj1Var, (Object) ceVar, (byte) 8);
            am3Var.presentFragment(pj1Var);
            return;
        }
        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
            Bundle bundle = new Bundle();
            Boolean bool2 = am3Var.H.bot_participant;
            bundle.putLongArray("result", (bool2 == null || !bool2.booleanValue()) ? new long[]{am3Var.getUserConfig().e()} : new long[]{am3Var.getUserConfig().e(), am3Var.I});
            Boolean bool3 = am3Var.H.forum;
            bundle.putInt("chatType", (bool3 == null || !bool3.booleanValue()) ? 4 : 5);
            bundle.putBoolean("canToggleTopics", false);
            ji5 ji5Var = new ji5(bundle);
            ji5Var.X = new xk3(am3Var, ceVar);
            am3Var.presentFragment(ji5Var);
        }
    }

    @Override // lm3
    public final void M(TLRPC.User user) {
        int i;
        i = ((e) this.d0).currentAccount;
        li7.s1(i).H3(null, user, null, 0, null, false, false);
    }

    @Override // lm3
    public final boolean O() {
        return this.d0.T0 == 0;
    }

    @Override // lm3, df9
    public final void f() {
        b();
        int i = zl3.M;
        try {
            super.f();
        } catch (Exception e) {
            lf4.g(e, true);
        }
        am3 am3Var = this.d0;
        if (am3Var.T0 == 15) {
            am3Var.k0.setVisibility(this.V ? 8 : 0);
        }
    }

    @Override // lm3, th3
    public final void o(xh3 xh3Var) {
        int i;
        if (xh3Var.getMessage() != null) {
            am3 am3Var = this.d0;
            z6c z6cVar = am3Var.getMessagesController().j4;
            long j = -xh3Var.getDialogId();
            i = ((e) am3Var).currentAccount;
            TLRPC.TL_forumTopic f = z6cVar.f(j, ca7.c2(i, xh3Var.getMessage().k, true, false));
            if (f != null) {
                if (am3Var.n2) {
                    am3Var.k3(xh3Var.getDialogId(), f.id, false, null);
                } else {
                    zr4.n(am3Var, -xh3Var.getDialogId(), f, 0);
                }
            }
        }
    }

    @Override // lm3, th3
    public final void w(xh3 xh3Var) {
        zl3 zl3Var = this.c0;
        zl3Var.a.getClass();
        this.d0.E4(xh3Var, RecyclerView.S(xh3Var), 0.0f, zl3Var.d);
    }
}
