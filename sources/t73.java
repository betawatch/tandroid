// default package

import java.io.IOException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class t73 extends IOException {
    public final int a;

    public t73(int i) {
        this.a = i;
    }

    public t73(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public t73(String str, int i) {
        super(str);
        this.a = i;
    }

    public t73(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
