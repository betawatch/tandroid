// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class loe extends aqe {
    public final yke a;

    public loe(yke ykeVar) {
        this.a = ykeVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        aqe aqeVar = (aqe) obj;
        int zza = aqeVar.zza();
        int c = aqe.c((byte) 64);
        if (c != zza) {
            return c - aqeVar.zza();
        }
        yke ykeVar = ((loe) aqeVar).a;
        yke ykeVar2 = this.a;
        byte[] bArr = ykeVar2.b;
        int length = bArr.length;
        byte[] bArr2 = ykeVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return zie.a.compare(ykeVar2.p(), ykeVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || loe.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((loe) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(aqe.c((byte) 64)), this.a});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        xge xgeVar;
        int i;
        boolean z;
        dhe dheVar = uhe.d;
        uhe uheVar = dheVar.c;
        if (uheVar == null) {
            xge xgeVar2 = dheVar.a;
            char[] cArr = xgeVar2.b;
            int i2 = 0;
            while (true) {
                if (i2 >= cArr.length) {
                    xgeVar = xgeVar2;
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
                        qmb.g("Cannot call upperCase() on a mixed-case alphabet");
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
                    xgeVar = new xge(xgeVar2.a.concat(".upperCase()"), cArr2);
                    byte[] bArr = xgeVar.g;
                    if (xgeVar2.h && !xgeVar.h) {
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
                                    qmb.g(zaf.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                    return null;
                                }
                                copyOf[i5] = b;
                            }
                        }
                        xgeVar = new xge(xgeVar.a.concat(".ignoreCase()"), xgeVar.b, copyOf, true);
                    }
                }
            }
            uheVar = xgeVar == xgeVar2 ? dheVar : new dhe(xgeVar);
            dheVar.c = uheVar;
        }
        byte[] p = this.a.p();
        return sw6.o("h'", uheVar.c(p.length, p), "'");
    }

    @Override // aqe
    public final int zza() {
        return aqe.c((byte) 64);
    }
}
