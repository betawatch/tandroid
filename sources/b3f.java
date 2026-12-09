// default package

import java.io.IOException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class b3f extends IOException {
    public static b3f a() {
        return new b3f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static b3f b() {
        return new b3f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static b3f c() {
        return new b3f("Protocol message had invalid UTF-8.");
    }
}
