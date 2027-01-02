// default package

import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ld7 {
    public final int a;
    public final HashSet b = new HashSet();
    public boolean c;
    public boolean d;

    public ld7(int i) {
        this.a = i;
        if (this.c || this.d) {
            return;
        }
        this.c = true;
        cxd cxdVar = new cxd();
        cxdVar.hash = 0L;
        ConnectionsManager.getInstance(i).sendRequest(cxdVar, new df5(this, (byte) 11));
    }
}
