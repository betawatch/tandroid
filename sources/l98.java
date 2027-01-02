// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class l98 extends e49 {
    public static final String c;
    public final float b;

    static {
        String str = ojf.a;
        c = "1";
    }

    public l98(float f) {
        d7i.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // e49
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // e49
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(e49.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l98) {
            return this.b == ((l98) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public l98() {
        this.b = -1.0f;
    }
}
