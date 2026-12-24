// default package

import java.io.IOException;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class aa3 extends IOException {
    public final int a;

    public aa3(int i) {
        this.a = i;
    }

    public aa3(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public aa3(String str, int i) {
        super(str);
        this.a = i;
    }

    public aa3(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
