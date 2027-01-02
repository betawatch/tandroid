// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hrg extends zqg {
    public final nz8 a;

    public hrg(nz8 nz8Var) {
        this.a = nz8Var;
    }

    @Override // zqg
    public final Object a() {
        return this.a;
    }

    @Override // zqg
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hrg) {
            return this.a.equals(((hrg) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return tm6.p("Optional.of(", this.a.toString(), ")");
    }
}
