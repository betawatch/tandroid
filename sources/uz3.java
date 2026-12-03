// default package

import java.io.IOException;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class uz3 {
    public static final vz3 a;

    static {
        try {
            a = new vz3();
        } catch (IOException e) {
            xt3.f("Unable to open emoji.pack", e);
        }
    }
}
