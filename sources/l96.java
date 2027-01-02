// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class l96 {
    public final Object a;
    public n41 b = new n41();
    public boolean c;
    public boolean d;

    public l96(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l96.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((l96) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
