// default package

import java.io.IOException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class t93 extends IOException {
    public final int a;

    public t93(int i) {
        this.a = i;
    }

    public t93(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public t93(String str, int i) {
        super(str);
        this.a = i;
    }

    public t93(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
