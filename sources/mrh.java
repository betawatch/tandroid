// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mrh extends bth {
    public final znh a;

    public mrh(znh znhVar) {
        this.a = znhVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        bth bthVar = (bth) obj;
        int zza = bthVar.zza();
        int c = bth.c((byte) 64);
        if (c != zza) {
            return c - bthVar.zza();
        }
        znh znhVar = ((mrh) bthVar).a;
        znh znhVar2 = this.a;
        byte[] bArr = znhVar2.b;
        int length = bArr.length;
        byte[] bArr2 = znhVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return bmh.a.compare(znhVar2.p(), znhVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mrh.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((mrh) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(bth.c((byte) 64)), this.a});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        zjh zjhVar;
        int i;
        boolean z;
        fkh fkhVar = wkh.d;
        wkh wkhVar = fkhVar.c;
        if (wkhVar == null) {
            zjh zjhVar2 = fkhVar.a;
            char[] cArr = zjhVar2.b;
            int i2 = 0;
            while (true) {
                if (i2 >= cArr.length) {
                    zjhVar = zjhVar2;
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
                        une.b("Cannot call upperCase() on a mixed-case alphabet");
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
                    zjhVar = new zjh(zjhVar2.a.concat(".upperCase()"), cArr2);
                    byte[] bArr = zjhVar.g;
                    if (zjhVar2.h && !zjhVar.h) {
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
                                    une.b(ygi.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                    return null;
                                }
                                copyOf[i5] = b;
                            }
                        }
                        zjhVar = new zjh(zjhVar.a.concat(".ignoreCase()"), zjhVar.b, copyOf, true);
                    }
                }
            }
            wkhVar = zjhVar == zjhVar2 ? fkhVar : new fkh(zjhVar);
            fkhVar.c = wkhVar;
        }
        byte[] p = this.a.p();
        return zo6.o("h'", wkhVar.c(p.length, p), "'");
    }

    @Override // bth
    public final int zza() {
        return bth.c((byte) 64);
    }
}
