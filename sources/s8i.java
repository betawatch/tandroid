// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class s8i {
    public final String a;
    public final String b;
    public final boolean c;

    public s8i(String str, String str2, boolean z) {
        ryh.f(str);
        this.a = str;
        ryh.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s8i)) {
            return false;
        }
        s8i s8iVar = (s8i) obj;
        return kxh.a(this.a, s8iVar.a) && kxh.a(this.b, s8iVar.b) && kxh.a(null, null) && this.c == s8iVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        ryh.h(null);
        throw null;
    }
}
