// default package

import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gk7 {
    public final int a;
    public final HashSet b = new HashSet();
    public boolean c;
    public boolean d;

    public gk7(int i) {
        this.a = i;
        if (this.c || this.d) {
            return;
        }
        this.c = true;
        vnd vndVar = new vnd();
        vndVar.hash = 0L;
        ConnectionsManager.getInstance(i).sendRequest(vndVar, new yj5(this, (byte) 11));
    }
}
