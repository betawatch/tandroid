// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class aw6 {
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
    public final sr5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final or5 g;
    public final byte[] h;

    static {
        String str = mhc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public aw6(zv6 zv6Var) {
        y1f.p((zv6Var.f && zv6Var.b == null) ? false : true);
        UUID uuid = zv6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = zv6Var.b;
        this.c = zv6Var.c;
        this.d = zv6Var.d;
        this.f = zv6Var.f;
        this.e = zv6Var.e;
        this.g = zv6Var.g;
        byte[] bArr = zv6Var.h;
        this.h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aw6)) {
            return false;
        }
        aw6 aw6Var = (aw6) obj;
        return this.a.equals(aw6Var.a) && Objects.equals(this.b, aw6Var.b) && Objects.equals(this.c, aw6Var.c) && this.d == aw6Var.d && this.f == aw6Var.f && this.e == aw6Var.e && this.g.equals(aw6Var.g) && Arrays.equals(this.h, aw6Var.h);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        return Arrays.hashCode(this.h) + ((this.g.hashCode() + ((((((((this.c.hashCode() + ((hashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31)) * 31);
    }
}
