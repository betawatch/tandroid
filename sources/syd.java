// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class syd extends IOException {
    public static syd a() {
        return new syd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static syd b() {
        return new syd("Failed to parse the message.");
    }
}
