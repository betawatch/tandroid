// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ak6 {
    public final Object a;
    public n51 b = new n51();
    public boolean c;
    public boolean d;

    public ak6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ak6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((ak6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
