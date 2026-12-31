// default package

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class a5b {
    public final String a;
    public final String b;
    public final b5b c;

    public a5b(String str, String str2, b5b b5bVar) {
        this.a = str;
        this.b = str2;
        this.c = b5bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a5b)) {
            return false;
        }
        a5b a5bVar = (a5b) obj;
        return this.a.equals(a5bVar.a) && this.b.equals(a5bVar.b) && this.c.equals(a5bVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
