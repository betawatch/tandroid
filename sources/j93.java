// default package

import java.io.IOException;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
