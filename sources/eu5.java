// default package

import java.io.IOException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class eu5 extends IOException {
    public boolean a;

    public static eu5 a() {
        return new eu5("Protocol message had invalid UTF-8.");
    }

    public static du5 b() {
        return new du5("Protocol message tag had invalid wire type.");
    }

    public static eu5 c() {
        return new eu5("CodedInputStream encountered a malformed varint.");
    }

    public static eu5 d() {
        return new eu5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static eu5 e() {
        return new eu5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
