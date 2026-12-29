// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class lgb {
    public int a;
    public View b;

    public lgb() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, jgb jgbVar) {
        int i = t9f.w0;
        this.a = i;
        this.b = view;
        mk7 w1 = mk7.w1(i);
        w1.S1().g0(j, true);
        view.invalidate();
        hde hdeVar = new hde();
        hdeVar.peer = mk7.w1(this.a).n1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(hdeVar, new ut2(this, j, view, jgbVar, w1, (byte) 3));
    }
}
