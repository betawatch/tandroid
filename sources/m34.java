// default package

import java.io.IOException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class m34 {
    public static final n34 a;

    static {
        try {
            a = new n34();
        } catch (IOException e) {
            au3.f("Unable to open emoji.pack", e);
        }
    }
}
