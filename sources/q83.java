// default package

import java.io.IOException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
