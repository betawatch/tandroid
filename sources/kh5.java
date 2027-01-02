// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kh5 extends e49 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = ojf.a;
        d = "1";
        e = "2";
    }

    public kh5() {
        this.b = false;
        this.c = false;
    }

    @Override // e49
    public final boolean b() {
        return this.b;
    }

    @Override // e49
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(e49.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kh5)) {
            return false;
        }
        kh5 kh5Var = (kh5) obj;
        return this.c == kh5Var.c && this.b == kh5Var.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public kh5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
