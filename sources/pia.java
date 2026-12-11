// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pia implements vb1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final /* synthetic */ SessionsActivity c;

    public pia(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override // vb1
    public final void A(String str) {
        TLObject tLObject = this.a;
        byte b = 0;
        if (!(tLObject instanceof TLRPC.TL_authorization)) {
            if (this.b != null) {
                am.f3(new oia(this, b));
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
    public final boolean K(String str, ob1 ob1Var) {
        this.a = null;
        this.b = null;
        am.g3(new ep9((Object) this, str, (Object) ob1Var, (byte) 20), 750L);
        return true;
    }

    @Override // vb1
    public final String d0() {
        return null;
    }

    @Override // vb1
    public final void onDismiss() {
    }

    @Override // vb1
    public final void w0(rn7 rn7Var) {
    }
}
