// default package

import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ag7 {
    public final int a;
    public final HashSet b = new HashSet();
    public boolean c;
    public boolean d;

    public ag7(int i) {
        this.a = i;
        if (this.c || this.d) {
            return;
        }
        this.c = true;
        xwd xwdVar = new xwd();
        xwdVar.hash = 0L;
        ConnectionsManager.getInstance(i).sendRequest(xwdVar, new zg5(this, (byte) 11));
    }
}
