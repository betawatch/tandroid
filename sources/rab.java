// default package

import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rab {
    public final String a;
    public final String b;
    public final sab c;

    public rab(String str, String str2, sab sabVar) {
        this.a = str;
        this.b = str2;
        this.c = sabVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rab)) {
            return false;
        }
        rab rabVar = (rab) obj;
        return this.a.equals(rabVar.a) && this.b.equals(rabVar.b) && this.c.equals(rabVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
