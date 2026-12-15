// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class r0e extends IOException {
    public static r0e a() {
        return new r0e("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static r0e b() {
        return new r0e("Failed to parse the message.");
    }
}
