// default package

import java.io.IOException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
