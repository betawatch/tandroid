// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class c8b {
    public final int a;
    public final long b;
    public final Uri c;
    public final js5 d;
    public final js5 e;

    public c8b(int i, long j, Uri uri, te9 te9Var, te9 te9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = js5.q(te9Var);
        this.e = js5.q(te9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c8b)) {
            return false;
        }
        c8b c8bVar = (c8b) obj;
        return this.a == c8bVar.a && this.b == c8bVar.b && Objects.equals(this.c, c8bVar.c) && Objects.equals(this.d, c8bVar.d) && Objects.equals(this.e, c8bVar.e);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
