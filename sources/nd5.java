// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class nd5 extends yp {
    public final /* synthetic */ jg5 c;

    public nd5(jg5 jg5Var) {
        this.c = jg5Var;
    }

    @Override // yp
    public final int i(int i) {
        int size = this.c.c4.e.size();
        if (size <= 1 || size == 2) {
            return 6;
        }
        return (size != 3 || i == 0 || i == 1) ? 3 : 6;
    }
}
