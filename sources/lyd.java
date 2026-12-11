// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class lyd extends IOException {
    public static lyd a() {
        return new lyd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static lyd b() {
        return new lyd("Failed to parse the message.");
    }
}
