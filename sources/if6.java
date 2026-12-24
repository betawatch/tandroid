// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class if6 {
    public final Object a;
    public t41 b = new t41();
    public boolean c;
    public boolean d;

    public if6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || if6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((if6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
