// default package

import java.io.IOException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
