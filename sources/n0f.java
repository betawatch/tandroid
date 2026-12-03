// default package

import java.io.IOException;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class n0f extends IOException {
    public static n0f a() {
        return new n0f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static n0f b() {
        return new n0f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static n0f c() {
        return new n0f("Protocol message had invalid UTF-8.");
    }
}
