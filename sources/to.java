// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
