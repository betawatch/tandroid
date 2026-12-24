// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class txb {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final xv5 e = xv5.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final xv5 f = xv5.p(3, "dot", "sesame", "circle");
    public static final xv5 g = xv5.p(2, "filled", "open");
    public static final xv5 h = xv5.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public txb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
