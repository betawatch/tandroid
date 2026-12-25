// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hl6 {
    public final Object a;
    public l61 b = new l61();
    public boolean c;
    public boolean d;

    public hl6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hl6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((hl6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
