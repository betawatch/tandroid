// default package

import java.io.IOException;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
