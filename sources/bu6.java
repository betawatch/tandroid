// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class bu6 {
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
    public final sp5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final op5 g;
    public final byte[] h;

    static {
        String str = xec.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public bu6(au6 au6Var) {
        yye.p((au6Var.f && au6Var.b == null) ? false : true);
        UUID uuid = au6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = au6Var.b;
        this.c = au6Var.c;
        this.d = au6Var.d;
        this.f = au6Var.f;
        this.e = au6Var.e;
        this.g = au6Var.g;
        byte[] bArr = au6Var.h;
        this.h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bu6)) {
            return false;
        }
        bu6 bu6Var = (bu6) obj;
        return this.a.equals(bu6Var.a) && Objects.equals(this.b, bu6Var.b) && Objects.equals(this.c, bu6Var.c) && this.d == bu6Var.d && this.f == bu6Var.f && this.e == bu6Var.e && this.g.equals(bu6Var.g) && Arrays.equals(this.h, bu6Var.h);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        return Arrays.hashCode(this.h) + ((this.g.hashCode() + ((((((((this.c.hashCode() + ((hashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31)) * 31);
    }
}
