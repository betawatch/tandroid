// default package

import java.io.IOException;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
