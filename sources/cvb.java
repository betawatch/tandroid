// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class cvb {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final iv5 e = iv5.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final iv5 f = iv5.p(3, "dot", "sesame", "circle");
    public static final iv5 g = iv5.p(2, "filled", "open");
    public static final iv5 h = iv5.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public cvb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
