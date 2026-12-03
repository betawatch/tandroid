// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ka5 extends lp {
    public final /* synthetic */ fd5 c;

    public ka5(fd5 fd5Var) {
        this.c = fd5Var;
    }

    @Override // lp
    public final int i(int i) {
        int size = this.c.c4.e.size();
        if (size <= 1 || size == 2) {
            return 6;
        }
        return (size != 3 || i == 0 || i == 1) ? 3 : 6;
    }
}
