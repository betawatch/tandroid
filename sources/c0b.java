// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class c0b {
    public final int a;
    public final long b;
    public final Uri c;
    public final xp5 d;
    public final xp5 e;

    public c0b(int i, long j, Uri uri, da9 da9Var, da9 da9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = xp5.q(da9Var);
        this.e = xp5.q(da9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0b)) {
            return false;
        }
        c0b c0bVar = (c0b) obj;
        return this.a == c0bVar.a && this.b == c0bVar.b && Objects.equals(this.c, c0bVar.c) && Objects.equals(this.d, c0bVar.d) && Objects.equals(this.e, c0bVar.e);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
