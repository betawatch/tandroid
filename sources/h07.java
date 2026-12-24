// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class h07 {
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
    public final pv5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final lv5 g;
    public final byte[] h;

    static {
        String str = spc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public h07(g07 g07Var) {
        vaf.p((g07Var.f && g07Var.b == null) ? false : true);
        UUID uuid = g07Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = g07Var.b;
        this.c = g07Var.c;
        this.d = g07Var.d;
        this.f = g07Var.f;
        this.e = g07Var.e;
        this.g = g07Var.g;
        byte[] bArr = g07Var.h;
        this.h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h07)) {
            return false;
        }
        h07 h07Var = (h07) obj;
        return this.a.equals(h07Var.a) && Objects.equals(this.b, h07Var.b) && Objects.equals(this.c, h07Var.c) && this.d == h07Var.d && this.f == h07Var.f && this.e == h07Var.e && this.g.equals(h07Var.g) && Arrays.equals(this.h, h07Var.h);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        return Arrays.hashCode(this.h) + ((this.g.hashCode() + ((((((((this.c.hashCode() + ((hashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31)) * 31);
    }
}
