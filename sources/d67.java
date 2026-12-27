// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class d67 {
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public final UUID a;
    public final Uri b;
    public final x06 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final t06 g;
    public final byte[] h;

    static {
        String str = ghe.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public d67(c67 c67Var) {
        i4h.q((c67Var.f && c67Var.b == null) ? false : true);
        UUID uuid = c67Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = c67Var.b;
        this.c = c67Var.c;
        this.d = c67Var.d;
        this.f = c67Var.f;
        this.e = c67Var.e;
        this.g = c67Var.g;
        byte[] bArr = c67Var.h;
        this.h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d67)) {
            return false;
        }
        d67 d67Var = (d67) obj;
        return this.a.equals(d67Var.a) && Objects.equals(this.b, d67Var.b) && Objects.equals(this.c, d67Var.c) && this.d == d67Var.d && this.f == d67Var.f && this.e == d67Var.e && this.g.equals(d67Var.g) && Arrays.equals(this.h, d67Var.h);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        return Arrays.hashCode(this.h) + ((this.g.hashCode() + ((((((((this.c.hashCode() + ((hashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31)) * 31);
    }
}
