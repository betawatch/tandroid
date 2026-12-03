// default package

import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class kpe extends zqe {
    public final xle a;

    public kpe(xle xleVar) {
        this.a = xleVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        zqe zqeVar = (zqe) obj;
        int zza = zqeVar.zza();
        int c = zqe.c((byte) 64);
        if (c != zza) {
            return c - zqeVar.zza();
        }
        xle xleVar = ((kpe) zqeVar).a;
        xle xleVar2 = this.a;
        byte[] bArr = xleVar2.b;
        int length = bArr.length;
        byte[] bArr2 = xleVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return yje.a.compare(xleVar2.p(), xleVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kpe.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((kpe) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zqe.c((byte) 64)), this.a});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        whe wheVar;
        int i;
        boolean z;
        cie cieVar = tie.d;
        tie tieVar = cieVar.c;
        if (tieVar == null) {
            whe wheVar2 = cieVar.a;
            char[] cArr = wheVar2.b;
            int i2 = 0;
            while (true) {
                if (i2 >= cArr.length) {
                    wheVar = wheVar2;
                    break;
                }
                char c = cArr[i2];
                if (c < 'a' || c > 'z') {
                    i2++;
                } else {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= cArr.length) {
                            z = false;
                            break;
                        }
                        char c2 = cArr[i3];
                        if (c2 >= 'A' && c2 <= 'Z') {
                            z = true;
                            break;
                        }
                        i3++;
                    }
                    if (z) {
                        jnb.g("Cannot call upperCase() on a mixed-case alphabet");
                        return null;
                    }
                    char[] cArr2 = new char[cArr.length];
                    for (int i4 = 0; i4 < cArr.length; i4++) {
                        char c3 = cArr[i4];
                        if (c3 >= 97 && c3 <= 122) {
                            c3 ^= 32;
                        }
                        cArr2[i4] = (char) c3;
                    }
                    wheVar = new whe(wheVar2.a.concat(".upperCase()"), cArr2);
                    byte[] bArr = wheVar.g;
                    if (wheVar2.h && !wheVar.h) {
                        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                        for (i = 65; i <= 90; i++) {
                            int i5 = i | 32;
                            byte b = bArr[i];
                            byte b2 = bArr[i5];
                            if (b == -1) {
                                copyOf[i] = b2;
                            } else {
                                char c4 = (char) i;
                                char c5 = (char) i5;
                                if (b2 != -1) {
                                    jnb.g(zbf.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                    return null;
                                }
                                copyOf[i5] = b;
                            }
                        }
                        wheVar = new whe(wheVar.a.concat(".ignoreCase()"), wheVar.b, copyOf, true);
                    }
                }
            }
            tieVar = wheVar == wheVar2 ? cieVar : new cie(wheVar);
            cieVar.c = tieVar;
        }
        byte[] p = this.a.p();
        return ig4.y("h'", tieVar.c(p.length, p), "'");
    }

    @Override // zqe
    public final int zza() {
        return zqe.c((byte) 64);
    }
}
