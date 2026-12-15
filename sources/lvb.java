// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class lvb {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final lv5 e = lv5.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final lv5 f = lv5.p(3, "dot", "sesame", "circle");
    public static final lv5 g = lv5.p(2, "filled", "open");
    public static final lv5 h = lv5.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public lvb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
