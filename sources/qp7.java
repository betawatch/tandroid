// default package

import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qp7 {
    public final int a;
    public final HashSet b = new HashSet();
    public boolean c;
    public boolean d;

    public qp7(int i) {
        this.a = i;
        if (this.c || this.d) {
            return;
        }
        this.c = true;
        mrc mrcVar = new mrc();
        mrcVar.hash = 0L;
        ConnectionsManager.getInstance(i).sendRequest(mrcVar, new jk5(this, (byte) 12));
    }
}
