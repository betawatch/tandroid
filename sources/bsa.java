// default package

import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bsa implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SessionsActivity b;

    public /* synthetic */ bsa(SessionsActivity sessionsActivity, byte b) {
        this.a = b;
        this.b = sessionsActivity;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        SessionsActivity sessionsActivity = this.b;
        switch (b) {
            case 0:
                rfc rfcVar = (rfc) obj;
                if (rfcVar != null) {
                    sessionsActivity.f = rfcVar.connected_bots;
                    if (sessionsActivity.a != null) {
                        sessionsActivity.z0();
                        sessionsActivity.a.f();
                        break;
                    }
                }
                break;
            default:
                sessionsActivity.v0((Boolean) obj);
                break;
        }
    }
}
