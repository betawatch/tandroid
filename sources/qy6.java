// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qy6 {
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
    public final gu5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final cu5 g;
    public final byte[] h;

    static {
        String str = wkc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public qy6(py6 py6Var) {
        p5f.p((py6Var.f && py6Var.b == null) ? false : true);
        UUID uuid = py6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = py6Var.b;
        this.c = py6Var.c;
        this.d = py6Var.d;
        this.f = py6Var.f;
        this.e = py6Var.e;
        this.g = py6Var.g;
        byte[] bArr = py6Var.h;
        this.h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qy6)) {
            return false;
        }
        qy6 qy6Var = (qy6) obj;
        return this.a.equals(qy6Var.a) && Objects.equals(this.b, qy6Var.b) && Objects.equals(this.c, qy6Var.c) && this.d == qy6Var.d && this.f == qy6Var.f && this.e == qy6Var.e && this.g.equals(qy6Var.g) && Arrays.equals(this.h, qy6Var.h);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        return Arrays.hashCode(this.h) + ((this.g.hashCode() + ((((((((this.c.hashCode() + ((hashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31)) * 31);
    }
}
