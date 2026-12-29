// default package

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class acb {
    public final String a;
    public final String b;
    public final bcb c;

    public acb(String str, String str2, bcb bcbVar) {
        this.a = str;
        this.b = str2;
        this.c = bcbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof acb)) {
            return false;
        }
        acb acbVar = (acb) obj;
        return this.a.equals(acbVar.a) && this.b.equals(acbVar.b) && this.c.equals(acbVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
