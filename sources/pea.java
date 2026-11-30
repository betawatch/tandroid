// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pea implements ma1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final /* synthetic */ SessionsActivity c;

    public pea(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override // ma1
    public final boolean C(String str, fa1 fa1Var) {
        this.a = null;
        this.b = null;
        hl.e3(new oq9((Object) this, (Object) str, (Object) fa1Var, (byte) 18), 750L);
        return true;
    }

    @Override // ma1
    public final String e0() {
        return null;
    }

    @Override // ma1
    public final void s(String str) {
        TLObject tLObject = this.a;
        byte b = 0;
        if (!(tLObject instanceof TLRPC.TL_authorization)) {
            if (this.b != null) {
                hl.d3(new oea(this, b));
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
            sessionsActivity.o0(false);
        } else {
            sessionsActivity.d.add(0, tL_authorization);
        }
        sessionsActivity.q0();
        sessionsActivity.a.f();
        sessionsActivity.r.m(0L, this.a, 11);
    }

    @Override // ma1
    public final void L0(qk7 qk7Var) {
    }

    @Override // ma1
    public final void onDismiss() {
    }
}
