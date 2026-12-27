// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class cqb {
    public int a;
    public View b;

    public cqb() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, aqb aqbVar) {
        int i = mfe.w0;
        this.a = i;
        this.b = view;
        kq7 w1 = kq7.w1(i);
        w1.S1().g0(j, true);
        view.invalidate();
        nid nidVar = new nid();
        nidVar.peer = kq7.w1(this.a).n1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(nidVar, new iw2(this, j, view, aqbVar, w1, (byte) 3));
    }
}
