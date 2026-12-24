// default package

import java.io.IOException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class pc3 extends IOException {
    public final int a;

    public pc3(int i) {
        this.a = i;
    }

    public pc3(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public pc3(String str, int i) {
        super(str);
        this.a = i;
    }

    public pc3(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
