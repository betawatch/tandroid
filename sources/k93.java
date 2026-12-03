// default package

import java.io.IOException;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class k93 extends IOException {
    public final int a;

    public k93(int i) {
        this.a = i;
    }

    public k93(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public k93(String str, int i) {
        super(str);
        this.a = i;
    }

    public k93(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
