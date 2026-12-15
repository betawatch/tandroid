// default package

import java.io.IOException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class fa3 extends IOException {
    public final int a;

    public fa3(int i) {
        this.a = i;
    }

    public fa3(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public fa3(String str, int i) {
        super(str);
        this.a = i;
    }

    public fa3(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
