// default package

import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class aj7 {
    public final int a;
    public final HashSet b = new HashSet();
    public boolean c;
    public boolean d;

    public aj7(int i) {
        this.a = i;
        if (this.c || this.d) {
            return;
        }
        this.c = true;
        ald aldVar = new ald();
        aldVar.hash = 0L;
        ConnectionsManager.getInstance(i).sendRequest(aldVar, new wj5(this, (byte) 11));
    }
}
