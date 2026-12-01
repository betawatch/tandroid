// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class bw6 {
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
    public final tr5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final pr5 g;
    public final byte[] h;

    static {
        String str = jhc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public bw6(aw6 aw6Var) {
        x1f.p((aw6Var.f && aw6Var.b == null) ? false : true);
        UUID uuid = aw6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = aw6Var.b;
        this.c = aw6Var.c;
        this.d = aw6Var.d;
        this.f = aw6Var.f;
        this.e = aw6Var.e;
        this.g = aw6Var.g;
        byte[] bArr = aw6Var.h;
        this.h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bw6)) {
            return false;
        }
        bw6 bw6Var = (bw6) obj;
        return this.a.equals(bw6Var.a) && Objects.equals(this.b, bw6Var.b) && Objects.equals(this.c, bw6Var.c) && this.d == bw6Var.d && this.f == bw6Var.f && this.e == bw6Var.e && this.g.equals(bw6Var.g) && Arrays.equals(this.h, bw6Var.h);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        return Arrays.hashCode(this.h) + ((this.g.hashCode() + ((((((((this.c.hashCode() + ((hashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31)) * 31);
    }
}
