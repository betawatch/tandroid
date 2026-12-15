// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class d0e extends IOException {
    public static d0e a() {
        return new d0e("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static d0e b() {
        return new d0e("Failed to parse the message.");
    }
}
