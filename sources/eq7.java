// default package

import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class eq7 {
    public final int a;
    public final HashSet b = new HashSet();
    public boolean c;
    public boolean d;

    public eq7(int i) {
        this.a = i;
        if (this.c || this.d) {
            return;
        }
        this.c = true;
        usc uscVar = new usc();
        uscVar.hash = 0L;
        ConnectionsManager.getInstance(i).sendRequest(uscVar, new lk5(this, (byte) 12));
    }
}
