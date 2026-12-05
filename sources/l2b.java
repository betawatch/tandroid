// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class l2b extends l99 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = wjc.a;
        d = "1";
        e = "2";
    }

    public l2b(int i, float f) {
        boolean z = false;
        q4f.e("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        q4f.e("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // l99
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // l99
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(l99.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l2b)) {
            return false;
        }
        l2b l2bVar = (l2b) obj;
        return this.b == l2bVar.b && this.c == l2bVar.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public l2b(int i) {
        q4f.e("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}
