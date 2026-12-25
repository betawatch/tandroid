// default package

import java.io.IOException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class nc3 extends IOException {
    public final int a;

    public nc3(int i) {
        this.a = i;
    }

    public nc3(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public nc3(String str, int i) {
        super(str);
        this.a = i;
    }

    public nc3(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
