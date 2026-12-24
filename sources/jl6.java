// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jl6 {
    public final Object a;
    public n61 b = new n61();
    public boolean c;
    public boolean d;

    public jl6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jl6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((jl6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
