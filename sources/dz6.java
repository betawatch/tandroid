// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class dz6 {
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
    public final dv5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final zu5 g;
    public final byte[] h;

    static {
        String str = pmc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public dz6(cz6 cz6Var) {
        m7f.p((cz6Var.f && cz6Var.b == null) ? false : true);
        UUID uuid = cz6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = cz6Var.b;
        this.c = cz6Var.c;
        this.d = cz6Var.d;
        this.f = cz6Var.f;
        this.e = cz6Var.e;
        this.g = cz6Var.g;
        byte[] bArr = cz6Var.h;
        this.h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dz6)) {
            return false;
        }
        dz6 dz6Var = (dz6) obj;
        return this.a.equals(dz6Var.a) && Objects.equals(this.b, dz6Var.b) && Objects.equals(this.c, dz6Var.c) && this.d == dz6Var.d && this.f == dz6Var.f && this.e == dz6Var.e && this.g.equals(dz6Var.g) && Arrays.equals(this.h, dz6Var.h);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        return Arrays.hashCode(this.h) + ((this.g.hashCode() + ((((((((this.c.hashCode() + ((hashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31)) * 31);
    }
}
