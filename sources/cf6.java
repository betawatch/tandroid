// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class cf6 {
    public final Object a;
    public f51 b = new f51();
    public boolean c;
    public boolean d;

    public cf6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cf6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((cf6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
