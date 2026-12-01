// default package

import java.io.IOException;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
