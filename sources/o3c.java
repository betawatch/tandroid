// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class o3c {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final g06 e = g06.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final g06 f = g06.p(3, "dot", "sesame", "circle");
    public static final g06 g = g06.p(2, "filled", "open");
    public static final g06 h = g06.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public o3c(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
