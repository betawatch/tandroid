// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class p57 {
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
    public final v06 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final r06 g;
    public final byte[] h;

    static {
        String str = ufe.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public p57(o57 o57Var) {
        v2h.q((o57Var.f && o57Var.b == null) ? false : true);
        UUID uuid = o57Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = o57Var.b;
        this.c = o57Var.c;
        this.d = o57Var.d;
        this.f = o57Var.f;
        this.e = o57Var.e;
        this.g = o57Var.g;
        byte[] bArr = o57Var.h;
        this.h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p57)) {
            return false;
        }
        p57 p57Var = (p57) obj;
        return this.a.equals(p57Var.a) && Objects.equals(this.b, p57Var.b) && Objects.equals(this.c, p57Var.c) && this.d == p57Var.d && this.f == p57Var.f && this.e == p57Var.e && this.g.equals(p57Var.g) && Arrays.equals(this.h, p57Var.h);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        return Arrays.hashCode(this.h) + ((this.g.hashCode() + ((((((((this.c.hashCode() + ((hashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31)) * 31);
    }
}
