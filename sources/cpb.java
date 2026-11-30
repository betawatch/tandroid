// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cpb {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final er5 e = er5.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final er5 f = er5.p(3, "dot", "sesame", "circle");
    public static final er5 g = er5.p(2, "filled", "open");
    public static final er5 h = er5.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public cpb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
