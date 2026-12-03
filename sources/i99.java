// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class i99 extends ka {
    public final ga9 c;

    public i99(int i, ga9 ga9Var) {
        super(i, false);
        this.c = ga9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i99.class == obj.getClass()) {
            i99 i99Var = (i99) obj;
            int i = this.a;
            int i2 = i99Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                ga9 ga9Var = this.c;
                return ga9Var != null && ga9Var.equals(i99Var.c);
            }
            if (i == i2) {
                return true;
            }
        }
        return false;
    }
}
