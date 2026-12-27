// default package

import java.io.IOException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class gc3 extends IOException {
    public final int a;

    public gc3(int i) {
        this.a = i;
    }

    public gc3(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public gc3(String str, int i) {
        super(str);
        this.a = i;
    }

    public gc3(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
