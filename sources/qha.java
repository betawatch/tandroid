// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qha implements lb1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final /* synthetic */ SessionsActivity c;

    public qha(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override // lb1
    public final boolean C(String str, eb1 eb1Var) {
        this.a = null;
        this.b = null;
        pl.f3(new ts9(this, str, eb1Var, (byte) 19), 750L);
        return true;
    }

    @Override // lb1
    public final String V() {
        return null;
    }

    @Override // lb1
    public final void v(String str) {
        TLObject tLObject = this.a;
        byte b = 0;
        if (!(tLObject instanceof TLRPC.TL_authorization)) {
            if (this.b != null) {
                pl.e3(new pha(this, b));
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

    @Override // lb1
    public final void m0(sm7 sm7Var) {
    }

    @Override // lb1
    public final void onDismiss() {
    }
}
