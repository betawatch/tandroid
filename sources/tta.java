// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class tta implements od1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final /* synthetic */ SessionsActivity c;

    public tta(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override // od1
    public final void C(String str) {
        TLObject tLObject = this.a;
        byte b = 0;
        if (!(tLObject instanceof TLRPC.TL_authorization)) {
            if (this.b != null) {
                cn.g3(new rta(this, b));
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

    @Override // od1
    public final boolean L(String str, hd1 hd1Var) {
        this.a = null;
        this.b = null;
        cn.h3(new sta((Object) this, (Object) str, (Object) hd1Var, (byte) 0), 750L);
        return true;
    }

    @Override // od1
    public final String w0() {
        return null;
    }

    @Override // od1
    public final void onDismiss() {
    }

    @Override // od1
    public final void K0(bw7 bw7Var) {
    }
}
