// default package

import java.io.IOException;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class q83 extends IOException {
    public final int a;

    public q83(int i) {
        this.a = i;
    }

    public q83(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public q83(String str, int i) {
        super(str);
        this.a = i;
    }

    public q83(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
