// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class seb {
    public int a;
    public View b;

    public seb() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, qeb qebVar) {
        int i = b6f.w0;
        this.a = i;
        this.b = view;
        gj7 w1 = gj7.w1(i);
        w1.S1().g0(j, true);
        view.invalidate();
        kae kaeVar = new kae();
        kaeVar.peer = gj7.w1(this.a).n1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(kaeVar, new tt2(this, j, view, qebVar, w1, (byte) 3));
    }
}
