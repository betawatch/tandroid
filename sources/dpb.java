// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class dpb {
    public int a;
    public View b;

    public dpb() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, bpb bpbVar) {
        int i = aee.w0;
        this.a = i;
        this.b = view;
        wp7 w1 = wp7.w1(i);
        w1.S1().g0(j, true);
        view.invalidate();
        dhd dhdVar = new dhd();
        dhdVar.peer = wp7.w1(this.a).n1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(dhdVar, new hw2(this, j, view, bpbVar, w1, (byte) 3));
    }
}
