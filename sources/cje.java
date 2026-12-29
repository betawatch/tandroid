// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class cje {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final rv5 e = rv5.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final rv5 f = rv5.p(3, "dot", "sesame", "circle");
    public static final rv5 g = rv5.p(2, "filled", "open");
    public static final rv5 h = rv5.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public cje(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
