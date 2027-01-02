// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class frh extends ush {
    public final tnh a;

    public frh(tnh tnhVar) {
        this.a = tnhVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ush ushVar = (ush) obj;
        int zza = ushVar.zza();
        int c = ush.c((byte) 64);
        if (c != zza) {
            return c - ushVar.zza();
        }
        tnh tnhVar = ((frh) ushVar).a;
        tnh tnhVar2 = this.a;
        byte[] bArr = tnhVar2.b;
        int length = bArr.length;
        byte[] bArr2 = tnhVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return ulh.a.compare(tnhVar2.p(), tnhVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || frh.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((frh) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(ush.c((byte) 64)), this.a});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        sjh sjhVar;
        int i;
        boolean z;
        yjh yjhVar = pkh.d;
        pkh pkhVar = yjhVar.c;
        if (pkhVar == null) {
            sjh sjhVar2 = yjhVar.a;
            char[] cArr = sjhVar2.b;
            int i2 = 0;
            while (true) {
                if (i2 >= cArr.length) {
                    sjhVar = sjhVar2;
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
                        fce.b("Cannot call upperCase() on a mixed-case alphabet");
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
                    sjhVar = new sjh(sjhVar2.a.concat(".upperCase()"), cArr2);
                    byte[] bArr = sjhVar.g;
                    if (sjhVar2.h && !sjhVar.h) {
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
                                    fce.b(lji.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                    return null;
                                }
                                copyOf[i5] = b;
                            }
                        }
                        sjhVar = new sjh(sjhVar.a.concat(".ignoreCase()"), sjhVar.b, copyOf, true);
                    }
                }
            }
            pkhVar = sjhVar == sjhVar2 ? yjhVar : new yjh(sjhVar);
            yjhVar.c = pkhVar;
        }
        byte[] p = this.a.p();
        return tm6.p("h'", pkhVar.c(p.length, p), "'");
    }

    @Override // ush
    public final int zza() {
        return ush.c((byte) 64);
    }
}
