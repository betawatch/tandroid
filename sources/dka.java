// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dka implements yb1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final /* synthetic */ SessionsActivity c;

    public dka(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override // yb1
    public final void I(String str) {
        TLObject tLObject = this.a;
        byte b = 0;
        if (!(tLObject instanceof TLRPC.TL_authorization)) {
            if (this.b != null) {
                bm.f3(new cka(this, b));
                return;
            }
            return;
        }
        TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) tLObject;
        boolean z = tL_authorization.password_pending;
        SessionsActivity sessionsActivity = this.c;
        if (z) {
            sessionsActivity.e.add(0, tL_authorization);
            sessionsActivity.V = 4;
            sessionsActivity.q0(false);
        } else {
            sessionsActivity.d.add(0, tL_authorization);
        }
        sessionsActivity.s0();
        sessionsActivity.a.f();
        sessionsActivity.r.m(0L, this.a, 11);
    }

    @Override // yb1
    public final String c1() {
        return null;
    }

    @Override // yb1
    public final boolean h0(String str, rb1 rb1Var) {
        this.a = null;
        this.b = null;
        bm.g3(new fq9((Object) this, (Object) str, (Object) rb1Var, (byte) 22), 750L);
        return true;
    }

    @Override // yb1
    public final void P1(so7 so7Var) {
    }

    @Override // yb1
    public final void onDismiss() {
    }
}
