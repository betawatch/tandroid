// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class cz6 {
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
    public final cv5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final yu5 g;
    public final byte[] h;

    static {
        String str = nmc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public cz6(bz6 bz6Var) {
        k7f.p((bz6Var.f && bz6Var.b == null) ? false : true);
        UUID uuid = bz6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = bz6Var.b;
        this.c = bz6Var.c;
        this.d = bz6Var.d;
        this.f = bz6Var.f;
        this.e = bz6Var.e;
        this.g = bz6Var.g;
        byte[] bArr = bz6Var.h;
        this.h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cz6)) {
            return false;
        }
        cz6 cz6Var = (cz6) obj;
        return this.a.equals(cz6Var.a) && Objects.equals(this.b, cz6Var.b) && Objects.equals(this.c, cz6Var.c) && this.d == cz6Var.d && this.f == cz6Var.f && this.e == cz6Var.e && this.g.equals(cz6Var.g) && Arrays.equals(this.h, cz6Var.h);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        return Arrays.hashCode(this.h) + ((this.g.hashCode() + ((((((((this.c.hashCode() + ((hashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31)) * 31);
    }
}
