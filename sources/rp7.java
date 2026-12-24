// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class rp7 implements nn7 {
    public final float a;
    public final float b;

    public rp7(float f, float f2) {
        vaf.e("Invalid latitude or longitude", f >= -90.0f && f <= 90.0f && f2 >= -180.0f && f2 <= 180.0f);
        this.a = f;
        this.b = f2;
    }

    @Override // nn7
    public final is4 a() {
        return null;
    }

    @Override // nn7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rp7.class == obj.getClass()) {
            rp7 rp7Var = (rp7) obj;
            if (this.a == rp7Var.a && this.b == rp7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.valueOf(this.b).hashCode() + ((Float.valueOf(this.a).hashCode() + 527) * 31);
    }

    public final String toString() {
        return "xyz: latitude=" + this.a + ", longitude=" + this.b;
    }

    @Override // nn7
    public final void b(v07 v07Var) {
    }
}
