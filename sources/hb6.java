// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
