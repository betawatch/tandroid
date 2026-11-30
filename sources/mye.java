// default package

import java.io.IOException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class mye extends IOException {
    public static mye a() {
        return new mye("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static mye b() {
        return new mye("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static mye c() {
        return new mye("Protocol message had invalid UTF-8.");
    }
}
