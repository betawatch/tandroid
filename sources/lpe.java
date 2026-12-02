// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class lpe extends are {
    public final yle a;

    public lpe(yle yleVar) {
        this.a = yleVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        are areVar = (are) obj;
        int zza = areVar.zza();
        int c = are.c((byte) 64);
        if (c != zza) {
            return c - areVar.zza();
        }
        yle yleVar = ((lpe) areVar).a;
        yle yleVar2 = this.a;
        byte[] bArr = yleVar2.b;
        int length = bArr.length;
        byte[] bArr2 = yleVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return zje.a.compare(yleVar2.p(), yleVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lpe.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((lpe) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(are.c((byte) 64)), this.a});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        xhe xheVar;
        int i;
        boolean z;
        die dieVar = uie.d;
        uie uieVar = dieVar.c;
        if (uieVar == null) {
            xhe xheVar2 = dieVar.a;
            char[] cArr = xheVar2.b;
            int i2 = 0;
            while (true) {
                if (i2 >= cArr.length) {
                    xheVar = xheVar2;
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
                        knb.g("Cannot call upperCase() on a mixed-case alphabet");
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
                    xheVar = new xhe(xheVar2.a.concat(".upperCase()"), cArr2);
                    byte[] bArr = xheVar.g;
                    if (xheVar2.h && !xheVar.h) {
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
                                    knb.g(acf.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                    return null;
                                }
                                copyOf[i5] = b;
                            }
                        }
                        xheVar = new xhe(xheVar.a.concat(".ignoreCase()"), xheVar.b, copyOf, true);
                    }
                }
            }
            uieVar = xheVar == xheVar2 ? dieVar : new die(xheVar);
            dieVar.c = uieVar;
        }
        byte[] p = this.a.p();
        return jg4.y("h'", uieVar.c(p.length, p), "'");
    }

    @Override // are
    public final int zza() {
        return are.c((byte) 64);
    }
}
