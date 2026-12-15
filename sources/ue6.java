// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ue6 {
    public final Object a;
    public w41 b = new w41();
    public boolean c;
    public boolean d;

    public ue6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ue6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((ue6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
