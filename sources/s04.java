// default package

import java.io.IOException;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class s04 {
    public static final t04 a;

    static {
        try {
            a = new t04();
        } catch (IOException e) {
            xu3.f("Unable to open emoji.pack", e);
        }
    }
}
