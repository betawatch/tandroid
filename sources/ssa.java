// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ssa implements md1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final /* synthetic */ SessionsActivity c;

    public ssa(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override // md1
    public final void C(String str) {
        TLObject tLObject = this.a;
        byte b = 0;
        if (!(tLObject instanceof TLRPC.TL_authorization)) {
            if (this.b != null) {
                cn.g3(new rsa(this, b));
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
            sessionsActivity.x0(false);
        } else {
            sessionsActivity.d.add(0, tL_authorization);
        }
        sessionsActivity.z0();
        sessionsActivity.a.f();
        sessionsActivity.r.m(0L, this.a, 11);
    }

    @Override // md1
    public final boolean L(String str, fd1 fd1Var) {
        this.a = null;
        this.b = null;
        cn.h3(new ig9((Object) this, (Object) str, (Object) fd1Var, (byte) 29), 750L);
        return true;
    }

    @Override // md1
    public final String v0() {
        return null;
    }

    @Override // md1
    public final void onDismiss() {
    }

    @Override // md1
    public final void J0(nv7 nv7Var) {
    }
}
