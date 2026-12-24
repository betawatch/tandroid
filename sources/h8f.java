// default package

import java.io.IOException;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class h8f extends IOException {
    public static h8f a() {
        return new h8f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static h8f b() {
        return new h8f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static h8f c() {
        return new h8f("Protocol message had invalid UTF-8.");
    }
}
