// default package

import java.io.IOException;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public class pze extends IOException {
    public static pze a() {
        return new pze("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static pze b() {
        return new pze("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static pze c() {
        return new pze("Protocol message had invalid UTF-8.");
    }
}
