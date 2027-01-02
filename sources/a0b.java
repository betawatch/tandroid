// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class a0b {
    public final String a;
    public final String b;
    public final b0b c;

    public a0b(String str, String str2, b0b b0bVar) {
        this.a = str;
        this.b = str2;
        this.c = b0bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0b)) {
            return false;
        }
        a0b a0bVar = (a0b) obj;
        return this.a.equals(a0bVar.a) && this.b.equals(a0bVar.b) && this.c.equals(a0bVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
