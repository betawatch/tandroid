// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class gge {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final pv5 e = pv5.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final pv5 f = pv5.p(3, "dot", "sesame", "circle");
    public static final pv5 g = pv5.p(2, "filled", "open");
    public static final pv5 h = pv5.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public gge(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
