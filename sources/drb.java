// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class drb {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final ws5 e = ws5.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final ws5 f = ws5.p(3, "dot", "sesame", "circle");
    public static final ws5 g = ws5.p(2, "filled", "open");
    public static final ws5 h = ws5.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public drb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
