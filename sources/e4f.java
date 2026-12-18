// default package

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class e4f extends t5f {
    public final q0f a;

    public e4f(q0f q0fVar) {
        this.a = q0fVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        t5f t5fVar = (t5f) obj;
        int zza = t5fVar.zza();
        int c = t5f.c((byte) 64);
        if (c != zza) {
            return c - t5fVar.zza();
        }
        q0f q0fVar = ((e4f) t5fVar).a;
        q0f q0fVar2 = this.a;
        byte[] bArr = q0fVar2.b;
        int length = bArr.length;
        byte[] bArr2 = q0fVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return rye.a.compare(q0fVar2.p(), q0fVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e4f.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((e4f) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(t5f.c((byte) 64)), this.a});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        pwe pweVar;
        int i;
        boolean z;
        vwe vweVar = mxe.d;
        mxe mxeVar = vweVar.c;
        if (mxeVar == null) {
            pwe pweVar2 = vweVar.a;
            char[] cArr = pweVar2.b;
            int i2 = 0;
            while (true) {
                if (i2 >= cArr.length) {
                    pweVar = pweVar2;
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
                        wzb.b("Cannot call upperCase() on a mixed-case alphabet");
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
                    pweVar = new pwe(pweVar2.a.concat(".upperCase()"), cArr2);
                    byte[] bArr = pweVar.g;
                    if (pweVar2.h && !pweVar.h) {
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
                                    wzb.b(jrf.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                    return null;
                                }
                                copyOf[i5] = b;
                            }
                        }
                        pweVar = new pwe(pweVar.a.concat(".ignoreCase()"), pweVar.b, copyOf, true);
                    }
                }
            }
            mxeVar = pweVar == pweVar2 ? vweVar : new vwe(pweVar);
            vweVar.c = mxeVar;
        }
        byte[] p = this.a.p();
        return ny6.m("h'", mxeVar.c(p.length, p), "'");
    }

    @Override // t5f
    public final int zza() {
        return t5f.c((byte) 64);
    }
}
