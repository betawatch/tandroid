// default package

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ush implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static ush d(byte... bArr) {
        bArr.getClass();
        jth jthVar = new jth(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return omi.a(jthVar);
        } finally {
            try {
                jthVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final ush b(Class cls) {
        if (cls.isInstance(this)) {
            return (ush) cls.cast(this);
        }
        throw new ksh(tm6.q("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
