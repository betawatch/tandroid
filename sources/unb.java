// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class unb {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final aq5 e = aq5.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final aq5 f = aq5.p(3, "dot", "sesame", "circle");
    public static final aq5 g = aq5.p(2, "filled", "open");
    public static final aq5 h = aq5.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public unb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
