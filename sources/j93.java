// default package

import java.io.IOException;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class j93 extends IOException {
    public final int a;

    public j93(int i) {
        this.a = i;
    }

    public j93(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public j93(String str, int i) {
        super(str);
        this.a = i;
    }

    public j93(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
