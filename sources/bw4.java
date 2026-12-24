// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bw4 extends u2 {
    public final /* synthetic */ byte d = 1;
    public final Iterable e;

    public bw4(b16 b16Var, int i) {
        super(b16Var.size(), i);
        this.e = b16Var;
    }

    @Override // u2
    public final Object a(int i) {
        byte b = this.d;
        Iterable iterable = this.e;
        switch (b) {
            case 0:
                return ((cw4) iterable).a[i].iterator();
            default:
                return ((b16) iterable).get(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bw4(cw4 cw4Var, int i) {
        super(i, 0);
        this.e = cw4Var;
    }
}
