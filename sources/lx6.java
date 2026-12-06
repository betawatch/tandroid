// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class lx6 {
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
    public final ct5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final ys5 g;
    public final byte[] h;

    static {
        String str = dkc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public lx6(kx6 kx6Var) {
        u4f.p((kx6Var.f && kx6Var.b == null) ? false : true);
        UUID uuid = kx6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = kx6Var.b;
        this.c = kx6Var.c;
        this.d = kx6Var.d;
        this.f = kx6Var.f;
        this.e = kx6Var.e;
        this.g = kx6Var.g;
        byte[] bArr = kx6Var.h;
        this.h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lx6)) {
            return false;
        }
        lx6 lx6Var = (lx6) obj;
        return this.a.equals(lx6Var.a) && Objects.equals(this.b, lx6Var.b) && Objects.equals(this.c, lx6Var.c) && this.d == lx6Var.d && this.f == lx6Var.f && this.e == lx6Var.e && this.g.equals(lx6Var.g) && Arrays.equals(this.h, lx6Var.h);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        return Arrays.hashCode(this.h) + ((this.g.hashCode() + ((((((((this.c.hashCode() + ((hashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31)) * 31);
    }
}
