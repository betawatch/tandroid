// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class tgf {
    public final String a;
    public final String b;
    public final boolean c;

    public tgf(String str, String str2, boolean z) {
        o5f.f(str);
        this.a = str;
        o5f.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tgf)) {
            return false;
        }
        tgf tgfVar = (tgf) obj;
        return m4f.a(this.a, tgfVar.a) && m4f.a(this.b, tgfVar.b) && m4f.a(null, null) && this.c == tgfVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        o5f.h(null);
        throw null;
    }
}
