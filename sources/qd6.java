// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qd6 implements hka {
    public final /* synthetic */ yd6 a;

    public qd6(yd6 yd6Var) {
        this.a = yd6Var;
    }

    @Override // hka
    public final void U() {
        yd6 yd6Var = this.a;
        rd6 rd6Var = yd6Var.R0;
        int W = rd6Var == null ? 0 : rd6Var.W(8);
        yd6Var.S0.setText(sc6.G(W, "LocationStories", new Object[0]));
        od6 od6Var = yd6Var.Q;
        boolean z = W > 0;
        if (od6Var.a0 != z) {
            od6Var.a0 = z;
            od6Var.f();
            yd6Var.R.z0(0, gl.M(200.0f), null);
        }
    }

    @Override // hka
    public final boolean W() {
        return false;
    }

    @Override // hka
    public final l99 d() {
        return this.a.R;
    }

    @Override // hka
    public final TLRPC.Chat e() {
        return null;
    }

    @Override // hka
    public final boolean g(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override // hka
    public final boolean u() {
        return true;
    }

    @Override // hka
    public final void H() {
    }
}
