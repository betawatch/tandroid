// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class ou8 {
    public final String a;
    public final String b;
    public final int c;

    public ou8(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ou8)) {
            return false;
        }
        ou8 ou8Var = (ou8) obj;
        return this.a.equals(ou8Var.a) && this.b.equals(ou8Var.b);
    }

    public final int hashCode() {
        return this.c;
    }
}
