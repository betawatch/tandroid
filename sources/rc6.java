// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rc6 {
    public final Object a;
    public r41 b = new r41();
    public boolean c;
    public boolean d;

    public rc6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rc6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((rc6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
