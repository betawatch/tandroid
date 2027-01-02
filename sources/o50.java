// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class o50 {
    public final wo4 a;
    public final up5 b;
    public final dze c;
    public final c17 d;

    public o50(f8a f8aVar) {
        this.a = (wo4) f8aVar.a;
        this.b = (up5) f8aVar.b;
        this.c = (dze) f8aVar.c;
        this.d = (c17) f8aVar.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o50)) {
            return false;
        }
        o50 o50Var = (o50) obj;
        return this.a.equals(o50Var.a) && Objects.equals(this.b, o50Var.b) && this.c.equals(o50Var.c) && Objects.equals(this.d, o50Var.d);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 961;
        up5 up5Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (up5Var == null ? 0 : up5Var.hashCode())) * 31)) * 31;
        c17 c17Var = this.d;
        return hashCode2 + (c17Var != null ? c17Var.hashCode() : 0);
    }
}
