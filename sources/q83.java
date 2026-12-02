// default package

import java.io.IOException;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public class q83 extends IOException {
    public final int a;

    public q83(int i) {
        this.a = i;
    }

    public q83(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public q83(String str, int i) {
        super(str);
        this.a = i;
    }

    public q83(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
