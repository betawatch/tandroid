// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fcb {
    public final int a;
    public final long b;
    public final Uri c;
    public final zu5 d;
    public final zu5 e;

    public fcb(int i, long j, Uri uri, ji9 ji9Var, ji9 ji9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = zu5.q(ji9Var);
        this.e = zu5.q(ji9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fcb)) {
            return false;
        }
        fcb fcbVar = (fcb) obj;
        return this.a == fcbVar.a && this.b == fcbVar.b && Objects.equals(this.c, fcbVar.c) && Objects.equals(this.d, fcbVar.d) && Objects.equals(this.e, fcbVar.e);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
