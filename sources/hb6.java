// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class hb6 {
    public final Object a;
    public z31 b = new z31();
    public boolean c;
    public boolean d;

    public hb6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hb6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((hb6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
