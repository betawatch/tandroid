// default package

import java.io.IOException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class p2i extends IOException {
    public static p2i a() {
        return new p2i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static p2i b() {
        return new p2i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static p2i c() {
        return new p2i("Protocol message had invalid UTF-8.");
    }
}
