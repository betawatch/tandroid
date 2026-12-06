// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bia implements qb1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final /* synthetic */ SessionsActivity c;

    public bia(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override // qb1
    public final void C(String str) {
        TLObject tLObject = this.a;
        byte b = 0;
        if (!(tLObject instanceof TLRPC.TL_authorization)) {
            if (this.b != null) {
                ul.e3(new aia(this, b));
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

    @Override // qb1
    public final boolean L(String str, jb1 jb1Var) {
        this.a = null;
        this.b = null;
        ul.f3(new et9(this, str, jb1Var, (byte) 19), 750L);
        return true;
    }

    @Override // qb1
    public final String c0() {
        return null;
    }

    @Override // qb1
    public final void onDismiss() {
    }

    @Override // qb1
    public final void w0(ym7 ym7Var) {
    }
}
