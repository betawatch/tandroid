// default package

import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class n9b {
    public final String a;
    public final String b;
    public final o9b c;

    public n9b(String str, String str2, o9b o9bVar) {
        this.a = str;
        this.b = str2;
        this.c = o9bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n9b)) {
            return false;
        }
        n9b n9bVar = (n9b) obj;
        return this.a.equals(n9bVar.a) && this.b.equals(n9bVar.b) && this.c.equals(n9bVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
