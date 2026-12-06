// default package

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class use implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static use d(byte... bArr) {
        bArr.getClass();
        jte jteVar = new jte(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return vff.a(jteVar);
        } finally {
            try {
                jteVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final use b(Class cls) {
        if (cls.isInstance(this)) {
            return (use) cls.cast(this);
        }
        throw new kse(xg4.q("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
