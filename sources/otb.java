// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class otb {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final nu5 e = nu5.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final nu5 f = nu5.p(3, "dot", "sesame", "circle");
    public static final nu5 g = nu5.p(2, "filled", "open");
    public static final nu5 h = nu5.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public otb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
