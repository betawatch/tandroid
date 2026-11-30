// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class dv6 {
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
    public final wq5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final sq5 g;
    public final byte[] h;

    static {
        String str = egc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public dv6(cv6 cv6Var) {
        u0f.p((cv6Var.f && cv6Var.b == null) ? false : true);
        UUID uuid = cv6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = cv6Var.b;
        this.c = cv6Var.c;
        this.d = cv6Var.d;
        this.f = cv6Var.f;
        this.e = cv6Var.e;
        this.g = cv6Var.g;
        byte[] bArr = cv6Var.h;
        this.h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dv6)) {
            return false;
        }
        dv6 dv6Var = (dv6) obj;
        return this.a.equals(dv6Var.a) && Objects.equals(this.b, dv6Var.b) && Objects.equals(this.c, dv6Var.c) && this.d == dv6Var.d && this.f == dv6Var.f && this.e == dv6Var.e && this.g.equals(dv6Var.g) && Arrays.equals(this.h, dv6Var.h);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        return Arrays.hashCode(this.h) + ((this.g.hashCode() + ((((((((this.c.hashCode() + ((hashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31)) * 31);
    }
}
