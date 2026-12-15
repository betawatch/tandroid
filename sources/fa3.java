// default package

import java.io.IOException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
