// default package

import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class buf {
    public final String a;
    public final String b;
    public final boolean c;

    public buf(String str, String str2, boolean z) {
        rjf.f(str);
        this.a = str;
        rjf.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof buf)) {
            return false;
        }
        buf bufVar = (buf) obj;
        return lif.a(this.a, bufVar.a) && lif.a(this.b, bufVar.b) && lif.a(null, null) && this.c == bufVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        rjf.h(null);
        throw null;
    }
}
