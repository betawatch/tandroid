// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ese {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final hs5 e = hs5.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final hs5 f = hs5.p(3, "dot", "sesame", "circle");
    public static final hs5 g = hs5.p(2, "filled", "open");
    public static final hs5 h = hs5.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public ese(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
