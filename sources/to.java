// default package

import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class to {
    public final int a;
    public final mo b;
    public final jo c;
    public final String d;

    public to(mo moVar, jo joVar, String str) {
        this.b = moVar;
        this.c = joVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{moVar, joVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof to)) {
            return false;
        }
        to toVar = (to) obj;
        return p1f.a(this.b, toVar.b) && p1f.a(this.c, toVar.c) && p1f.a(this.d, toVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
