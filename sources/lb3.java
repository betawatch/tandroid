// default package

import java.io.IOException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class lb3 extends IOException {
    public final int a;

    public lb3(int i) {
        this.a = i;
    }

    public lb3(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public lb3(String str, int i) {
        super(str);
        this.a = i;
    }

    public lb3(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
