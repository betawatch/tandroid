// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class p5c {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final n16 e = n16.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final n16 f = n16.p(3, "dot", "sesame", "circle");
    public static final n16 g = n16.p(2, "filled", "open");
    public static final n16 h = n16.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public p5c(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
