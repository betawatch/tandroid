// default package

import java.io.IOException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class l93 extends IOException {
    public final int a;

    public l93(int i) {
        this.a = i;
    }

    public l93(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public l93(String str, int i) {
        super(str);
        this.a = i;
    }

    public l93(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
