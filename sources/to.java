// default package

import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
        return q1f.a(this.b, toVar.b) && q1f.a(this.c, toVar.c) && q1f.a(this.d, toVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
