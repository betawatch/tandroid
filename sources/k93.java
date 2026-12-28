// default package

import java.io.IOException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
