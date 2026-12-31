// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ob6 {
    public final Object a;
    public t41 b = new t41();
    public boolean c;
    public boolean d;

    public ob6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ob6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((ob6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
