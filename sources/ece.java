// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class ece extends IOException {
    public static ece a() {
        return new ece("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static ece b() {
        return new ece("Failed to parse the message.");
    }
}
