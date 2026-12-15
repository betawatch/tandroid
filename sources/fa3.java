// default package

import java.io.IOException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
