// default package

import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class it5 {
    public static final it5 b;
    public final float a;

    static {
        to4 to4Var = new to4();
        to4Var.a = 0.5f;
        b = new it5(to4Var);
    }

    public it5(to4 to4Var) {
        this.a = to4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof it5) {
            return it5.class.equals(it5.class) && Float.compare(this.a, ((it5) obj).a) == 0 && o9f.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{it5.class, Float.valueOf(this.a), null});
    }
}
