// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class kqa {
    public static final kqa c = new kqa(-1, -1);
    public final int a;
    public final int b;

    static {
        new kqa(0, 0);
        String str = egc.a;
    }

    public kqa(int i, int i2) {
        u0f.f((i == -1 || i >= 0) && (i2 == -1 || i2 >= 0));
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof kqa) {
            kqa kqaVar = (kqa) obj;
            if (this.a == kqaVar.a && this.b == kqaVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        return this.b ^ ((i << 16) | (i >>> 16));
    }

    public final String toString() {
        return this.a + "x" + this.b;
    }
}
