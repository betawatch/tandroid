// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class iog extends xpg {
    public final vkg a;

    public iog(vkg vkgVar) {
        this.a = vkgVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        xpg xpgVar = (xpg) obj;
        int zza = xpgVar.zza();
        int c = xpg.c((byte) 64);
        if (c != zza) {
            return c - xpgVar.zza();
        }
        vkg vkgVar = ((iog) xpgVar).a;
        vkg vkgVar2 = this.a;
        byte[] bArr = vkgVar2.b;
        int length = bArr.length;
        byte[] bArr2 = vkgVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return wig.a.compare(vkgVar2.p(), vkgVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || iog.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((iog) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(xpg.c((byte) 64)), this.a});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        ugg uggVar;
        int i;
        boolean z;
        ahg ahgVar = rhg.d;
        rhg rhgVar = ahgVar.c;
        if (rhgVar == null) {
            ugg uggVar2 = ahgVar.a;
            char[] cArr = uggVar2.b;
            int i2 = 0;
            while (true) {
                if (i2 >= cArr.length) {
                    uggVar = uggVar2;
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
                        ujd.b("Cannot call upperCase() on a mixed-case alphabet");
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
                    uggVar = new ugg(uggVar2.a.concat(".upperCase()"), cArr2);
                    byte[] bArr = uggVar.g;
                    if (uggVar2.h && !uggVar.h) {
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
                                    ujd.b(tbh.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                    return null;
                                }
                                copyOf[i5] = b;
                            }
                        }
                        uggVar = new ugg(uggVar.a.concat(".ignoreCase()"), uggVar.b, copyOf, true);
                    }
                }
            }
            rhgVar = uggVar == uggVar2 ? ahgVar : new ahg(uggVar);
            ahgVar.c = rhgVar;
        }
        byte[] p = this.a.p();
        return cz6.n("h'", rhgVar.c(p.length, p), "'");
    }

    @Override // xpg
    public final int zza() {
        return xpg.c((byte) 64);
    }
}
