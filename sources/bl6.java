// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bl6 {
    public final Object a;
    public g61 b = new g61();
    public boolean c;
    public boolean d;

    public bl6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bl6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((bl6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
