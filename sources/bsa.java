// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bsa implements pc1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final /* synthetic */ SessionsActivity c;

    public bsa(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override // pc1
    public final void C(String str) {
        TLObject tLObject = this.a;
        byte b = 0;
        if (!(tLObject instanceof TLRPC.TL_authorization)) {
            if (this.b != null) {
                cm.f3(new asa(this, b));
                return;
            }
            return;
        }
        TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) tLObject;
        boolean z = tL_authorization.password_pending;
        SessionsActivity sessionsActivity = this.c;
        if (z) {
            sessionsActivity.e.add(0, tL_authorization);
            sessionsActivity.Y = 4;
            sessionsActivity.w0(false);
        } else {
            sessionsActivity.d.add(0, tL_authorization);
        }
        sessionsActivity.y0();
        sessionsActivity.a.f();
        sessionsActivity.r.m(0L, this.a, 11);
    }

    @Override // pc1
    public final boolean M(String str, ic1 ic1Var) {
        this.a = null;
        this.b = null;
        cm.g3(new es9(this, str, ic1Var, (byte) 25), 750L);
        return true;
    }

    @Override // pc1
    public final String O0() {
        return null;
    }

    @Override // pc1
    public final void onDismiss() {
    }

    @Override // pc1
    public final void x1(pu7 pu7Var) {
    }
}
