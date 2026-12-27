// default package

import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ata implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SessionsActivity b;

    public /* synthetic */ ata(SessionsActivity sessionsActivity, byte b) {
        this.a = b;
        this.b = sessionsActivity;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        SessionsActivity sessionsActivity = this.b;
        switch (b) {
            case 0:
                zgc zgcVar = (zgc) obj;
                if (zgcVar != null) {
                    sessionsActivity.f = zgcVar.connected_bots;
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
