// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fz6 {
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
    public final fv5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final bv5 g;
    public final byte[] h;

    static {
        String str = smc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public fz6(ez6 ez6Var) {
        o7f.p((ez6Var.f && ez6Var.b == null) ? false : true);
        UUID uuid = ez6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = ez6Var.b;
        this.c = ez6Var.c;
        this.d = ez6Var.d;
        this.f = ez6Var.f;
        this.e = ez6Var.e;
        this.g = ez6Var.g;
        byte[] bArr = ez6Var.h;
        this.h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fz6)) {
            return false;
        }
        fz6 fz6Var = (fz6) obj;
        return this.a.equals(fz6Var.a) && Objects.equals(this.b, fz6Var.b) && Objects.equals(this.c, fz6Var.c) && this.d == fz6Var.d && this.f == fz6Var.f && this.e == fz6Var.e && this.g.equals(fz6Var.g) && Arrays.equals(this.h, fz6Var.h);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        return Arrays.hashCode(this.h) + ((this.g.hashCode() + ((((((((this.c.hashCode() + ((hashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31)) * 31);
    }
}
