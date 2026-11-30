// default package

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class gne implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static gne d(byte... bArr) {
        bArr.getClass();
        vne vneVar = new vne(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return aaf.a(vneVar);
        } finally {
            try {
                vneVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final gne b(Class cls) {
        if (cls.isInstance(this)) {
            return (gne) cls.cast(this);
        }
        throw new wme(me4.q("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
