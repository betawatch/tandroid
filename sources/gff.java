// default package

import java.io.IOException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class gff extends IOException {
    public static gff a() {
        return new gff("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static gff b() {
        return new gff("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static gff c() {
        return new gff("Protocol message had invalid UTF-8.");
    }
}
