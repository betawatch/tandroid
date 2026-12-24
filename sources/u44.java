// default package

import java.io.IOException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class u44 {
    public static final v44 a;

    static {
        try {
            a = new v44();
        } catch (IOException e) {
            hv3.f("Unable to open emoji.pack", e);
        }
    }
}
