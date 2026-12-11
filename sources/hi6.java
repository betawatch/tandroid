// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hi6 implements spa {
    public final /* synthetic */ pi6 a;

    public hi6(pi6 pi6Var) {
        this.a = pi6Var;
    }

    @Override // spa
    public final void W() {
        pi6 pi6Var = this.a;
        ii6 ii6Var = pi6Var.R0;
        int Y = ii6Var == null ? 0 : ii6Var.Y(8);
        pi6Var.S0.setText(jh6.G(Y, "LocationStories", new Object[0]));
        fi6 fi6Var = pi6Var.Q;
        boolean z = Y > 0;
        if (fi6Var.a0 != z) {
            fi6Var.a0 = z;
            fi6Var.f();
            pi6Var.R.A0(0, am.M(200.0f), null);
        }
    }

    @Override // spa
    public final boolean Y() {
        return false;
    }

    @Override // spa
    public final ye9 d() {
        return this.a.R;
    }

    @Override // spa
    public final TLRPC.Chat f() {
        return null;
    }

    @Override // spa
    public final boolean g(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override // spa
    public final boolean v() {
        return true;
    }

    @Override // spa
    public final void K() {
    }
}
