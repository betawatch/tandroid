// default package

import java.io.IOException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class j93 extends IOException {
    public final int a;

    public j93(int i) {
        this.a = i;
    }

    public j93(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public j93(String str, int i) {
        super(str);
        this.a = i;
    }

    public j93(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
