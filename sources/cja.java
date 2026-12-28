// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cja implements ac1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final /* synthetic */ SessionsActivity c;

    public cja(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override // ac1
    public final String B0() {
        return null;
    }

    @Override // ac1
    public final void D(String str) {
        TLObject tLObject = this.a;
        byte b = 0;
        if (!(tLObject instanceof aqb)) {
            if (this.b != null) {
                nm.h3(new bja(this, b));
                return;
            }
            return;
        }
        aqb aqbVar = (aqb) tLObject;
        boolean z = aqbVar.password_pending;
        SessionsActivity sessionsActivity = this.c;
        if (z) {
            sessionsActivity.e.add(0, aqbVar);
            sessionsActivity.Y = 4;
            sessionsActivity.x0(false);
        } else {
            sessionsActivity.d.add(0, aqbVar);
        }
        sessionsActivity.z0();
        sessionsActivity.a.f();
        sessionsActivity.r.m(0L, this.a, 11);
    }

    @Override // ac1
    public final boolean U(String str, tb1 tb1Var) {
        this.a = null;
        this.b = null;
        nm.i3(new d89((Object) this, (Object) str, (Object) tb1Var, (byte) 29), 750L);
        return true;
    }

    @Override // ac1
    public final void onDismiss() {
    }

    @Override // ac1
    public final void N0(to7 to7Var) {
    }
}
