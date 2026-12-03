// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class uw6 {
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
    public final ns5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final js5 g;
    public final byte[] h;

    static {
        String str = hic.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public uw6(tw6 tw6Var) {
        w2f.p((tw6Var.f && tw6Var.b == null) ? false : true);
        UUID uuid = tw6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = tw6Var.b;
        this.c = tw6Var.c;
        this.d = tw6Var.d;
        this.f = tw6Var.f;
        this.e = tw6Var.e;
        this.g = tw6Var.g;
        byte[] bArr = tw6Var.h;
        this.h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uw6)) {
            return false;
        }
        uw6 uw6Var = (uw6) obj;
        return this.a.equals(uw6Var.a) && Objects.equals(this.b, uw6Var.b) && Objects.equals(this.c, uw6Var.c) && this.d == uw6Var.d && this.f == uw6Var.f && this.e == uw6Var.e && this.g.equals(uw6Var.g) && Arrays.equals(this.h, uw6Var.h);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        return Arrays.hashCode(this.h) + ((this.g.hashCode() + ((((((((this.c.hashCode() + ((hashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31)) * 31);
    }
}
