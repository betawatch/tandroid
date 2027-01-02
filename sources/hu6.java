// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hu6 {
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
    public final bq5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final xp5 g;
    public final byte[] h;

    static {
        String str = ojf.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public hu6(gu6 gu6Var) {
        d7i.q((gu6Var.f && gu6Var.b == null) ? false : true);
        UUID uuid = gu6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = gu6Var.b;
        this.c = gu6Var.c;
        this.d = gu6Var.d;
        this.f = gu6Var.f;
        this.e = gu6Var.e;
        this.g = gu6Var.g;
        byte[] bArr = gu6Var.h;
        this.h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hu6)) {
            return false;
        }
        hu6 hu6Var = (hu6) obj;
        return this.a.equals(hu6Var.a) && Objects.equals(this.b, hu6Var.b) && Objects.equals(this.c, hu6Var.c) && this.d == hu6Var.d && this.f == hu6Var.f && this.e == hu6Var.e && this.g.equals(hu6Var.g) && Arrays.equals(this.h, hu6Var.h);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        return Arrays.hashCode(this.h) + ((this.g.hashCode() + ((((((((this.c.hashCode() + ((hashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31)) * 31);
    }
}
