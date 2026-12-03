// default package

import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class gef {
    public final String a;
    public final String b;
    public final boolean c;

    public gef(String str, String str2, boolean z) {
        v2f.f(str);
        this.a = str;
        v2f.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gef)) {
            return false;
        }
        gef gefVar = (gef) obj;
        return q1f.a(this.a, gefVar.a) && q1f.a(this.b, gefVar.b) && q1f.a(null, null) && this.c == gefVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        v2f.h(null);
        throw null;
    }
}
