// default package

import java.io.IOException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class my5 extends IOException {
    public boolean a;

    public static my5 a() {
        return new my5("Protocol message had invalid UTF-8.");
    }

    public static ly5 b() {
        return new ly5("Protocol message tag had invalid wire type.");
    }

    public static my5 c() {
        return new my5("CodedInputStream encountered a malformed varint.");
    }

    public static my5 d() {
        return new my5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static my5 e() {
        return new my5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
