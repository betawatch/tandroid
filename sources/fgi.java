// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fgi {
    public final String a;
    public final String b;
    public final boolean c;

    public fgi(String str, String str2, boolean z) {
        z6i.f(str);
        this.a = str;
        z6i.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fgi)) {
            return false;
        }
        fgi fgiVar = (fgi) obj;
        return t5i.a(this.a, fgiVar.a) && t5i.a(this.b, fgiVar.b) && t5i.a(null, null) && this.c == fgiVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        z6i.h(null);
        throw null;
    }
}
