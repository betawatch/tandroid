// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class cma implements vb1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final /* synthetic */ SessionsActivity c;

    public cma(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override // vb1
    public final String D0() {
        return null;
    }

    @Override // vb1
    public final boolean J(String str, ob1 ob1Var) {
        this.a = null;
        this.b = null;
        bm.h3(new za9(this, str, ob1Var, (byte) 28), 750L);
        return true;
    }

    @Override // vb1
    public final void x(String str) {
        TLObject tLObject = this.a;
        byte b = 0;
        if (!(tLObject instanceof TLRPC.TL_authorization)) {
            if (this.b != null) {
                bm.g3(new bma(this, b));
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

    @Override // vb1
    public final void onDismiss() {
    }

    @Override // vb1
    public final void F0(wp7 wp7Var) {
    }
}
