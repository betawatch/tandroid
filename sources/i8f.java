// default package

import java.io.IOException;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class i8f extends IOException {
    public static i8f a() {
        return new i8f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static i8f b() {
        return new i8f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static i8f c() {
        return new i8f("Protocol message had invalid UTF-8.");
    }
}
