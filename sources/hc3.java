// default package

import java.io.IOException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class hc3 extends IOException {
    public final int a;

    public hc3(int i) {
        this.a = i;
    }

    public hc3(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public hc3(String str, int i) {
        super(str);
        this.a = i;
    }

    public hc3(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
