// default package

import java.io.IOException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class s83 extends IOException {
    public final int a;

    public s83(int i) {
        this.a = i;
    }

    public s83(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public s83(String str, int i) {
        super(str);
        this.a = i;
    }

    public s83(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
