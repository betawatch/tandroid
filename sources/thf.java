// default package

import java.io.IOException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class thf extends IOException {
    public static thf a() {
        return new thf("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static thf b() {
        return new thf("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static thf c() {
        return new thf("Protocol message had invalid UTF-8.");
    }
}
