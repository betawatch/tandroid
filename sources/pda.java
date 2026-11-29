// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pda implements mb1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final /* synthetic */ SessionsActivity c;

    public pda(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override // mb1
    public final boolean C(String str, fb1 fb1Var) {
        this.a = null;
        this.b = null;
        hm.d3(new cu9((Object) this, (Object) str, (Object) fb1Var, (byte) 12), 750L);
        return true;
    }

    @Override // mb1
    public final String e0() {
        return null;
    }

    @Override // mb1
    public final void s(String str) {
        TLObject tLObject = this.a;
        byte b = 0;
        if (!(tLObject instanceof TLRPC.TL_authorization)) {
            if (this.b != null) {
                hm.c3(new oda(this, b));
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
            sessionsActivity.p0(false);
        } else {
            sessionsActivity.d.add(0, tL_authorization);
        }
        sessionsActivity.r0();
        sessionsActivity.a.f();
        sessionsActivity.r.m(0L, this.a, 11);
    }

    @Override // mb1
    public final void onDismiss() {
    }

    @Override // mb1
    public final void L0(jk7 jk7Var) {
    }
}
