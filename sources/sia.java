// default package

import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sia implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SessionsActivity b;

    public /* synthetic */ sia(SessionsActivity sessionsActivity, byte b) {
        this.a = b;
        this.b = sessionsActivity;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        SessionsActivity sessionsActivity = this.b;
        switch (b) {
            case 0:
                e3d e3dVar = (e3d) obj;
                if (e3dVar != null) {
                    sessionsActivity.f = e3dVar.connected_bots;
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
