// default package

import java.io.IOException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class i2i extends IOException {
    public static i2i a() {
        return new i2i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static i2i b() {
        return new i2i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static i2i c() {
        return new i2i("Protocol message had invalid UTF-8.");
    }
}
