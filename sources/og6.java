// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class og6 implements jna {
    public final /* synthetic */ wg6 a;

    public og6(wg6 wg6Var) {
        this.a = wg6Var;
    }

    @Override // jna
    public final void W() {
        wg6 wg6Var = this.a;
        pg6 pg6Var = wg6Var.R0;
        int Y = pg6Var == null ? 0 : pg6Var.Y(8);
        wg6Var.S0.setText(qf6.G(Y, "LocationStories", new Object[0]));
        mg6 mg6Var = wg6Var.Q;
        boolean z = Y > 0;
        if (mg6Var.a0 != z) {
            mg6Var.a0 = z;
            mg6Var.f();
            wg6Var.R.A0(0, pl.M(200.0f), null);
        }
    }

    @Override // jna
    public final boolean Y() {
        return false;
    }

    @Override // jna
    public final mc9 e() {
        return this.a.R;
    }

    @Override // jna
    public final TLRPC.Chat f() {
        return null;
    }

    @Override // jna
    public final boolean g(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override // jna
    public final boolean u() {
        return true;
    }

    @Override // jna
    public final void K() {
    }
}
