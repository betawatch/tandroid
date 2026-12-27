// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lsa implements hd1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final /* synthetic */ SessionsActivity c;

    public lsa(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override // hd1
    public final boolean C(String str, ad1 ad1Var) {
        this.a = null;
        this.b = null;
        an.i3(new dg9((Object) this, (Object) str, (Object) ad1Var, (byte) 29), 750L);
        return true;
    }

    @Override // hd1
    public final String X() {
        return null;
    }

    @Override // hd1
    public final void t(String str) {
        TLObject tLObject = this.a;
        byte b = 0;
        if (!(tLObject instanceof TLRPC.TL_authorization)) {
            if (this.b != null) {
                an.h3(new ksa(this, b));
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

    @Override // hd1
    public final void onDismiss() {
    }

    @Override // hd1
    public final void B0(jv7 jv7Var) {
    }
}
