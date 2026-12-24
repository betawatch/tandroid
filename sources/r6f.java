// default package

import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class r6f extends g8f {
    public final e3f a;

    public r6f(e3f e3fVar) {
        this.a = e3fVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        g8f g8fVar = (g8f) obj;
        int zza = g8fVar.zza();
        int c = g8f.c((byte) 64);
        if (c != zza) {
            return c - g8fVar.zza();
        }
        e3f e3fVar = ((r6f) g8fVar).a;
        e3f e3fVar2 = this.a;
        byte[] bArr = e3fVar2.b;
        int length = bArr.length;
        byte[] bArr2 = e3fVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return f1f.a.compare(e3fVar2.p(), e3fVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r6f.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((r6f) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(g8f.c((byte) 64)), this.a});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        dze dzeVar;
        int i;
        boolean z;
        jze jzeVar = a0f.d;
        a0f a0fVar = jzeVar.c;
        if (a0fVar == null) {
            dze dzeVar2 = jzeVar.a;
            char[] cArr = dzeVar2.b;
            int i2 = 0;
            while (true) {
                if (i2 >= cArr.length) {
                    dzeVar = dzeVar2;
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
                        w5c.h("Cannot call upperCase() on a mixed-case alphabet");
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
                    dzeVar = new dze(dzeVar2.a.concat(".upperCase()"), cArr2);
                    byte[] bArr = dzeVar.g;
                    if (dzeVar2.h && !dzeVar.h) {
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
                                    w5c.h(wtf.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                    return null;
                                }
                                copyOf[i5] = b;
                            }
                        }
                        dzeVar = new dze(dzeVar.a.concat(".ignoreCase()"), dzeVar.b, copyOf, true);
                    }
                }
            }
            a0fVar = dzeVar == dzeVar2 ? jzeVar : new jze(dzeVar);
            jzeVar.c = a0fVar;
        }
        byte[] p = this.a.p();
        return yz6.m("h'", a0fVar.c(p.length, p), "'");
    }

    @Override // g8f
    public final int zza() {
        return g8f.c((byte) 64);
    }
}
