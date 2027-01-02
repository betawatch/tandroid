// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jta extends e49 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = ojf.a;
        d = "1";
        e = "2";
    }

    public jta(int i, float f) {
        boolean z = false;
        d7i.e("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        d7i.e("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // e49
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // e49
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(e49.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jta)) {
            return false;
        }
        jta jtaVar = (jta) obj;
        return this.b == jtaVar.b && this.c == jtaVar.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public jta(int i) {
        d7i.e("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}
