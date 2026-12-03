// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class crb {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final us5 e = us5.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final us5 f = us5.p(3, "dot", "sesame", "circle");
    public static final us5 g = us5.p(2, "filled", "open");
    public static final us5 h = us5.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public crb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
