// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class cc6 {
    public final Object a;
    public m41 b = new m41();
    public boolean c;
    public boolean d;

    public cc6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cc6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((cc6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
