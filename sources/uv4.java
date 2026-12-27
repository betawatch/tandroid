// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class uv4 extends u2 {
    public final /* synthetic */ byte d = 1;
    public final Iterable e;

    public uv4(r06 r06Var, int i) {
        super(r06Var.size(), i);
        this.e = r06Var;
    }

    @Override // u2
    public final Object a(int i) {
        byte b = this.d;
        Iterable iterable = this.e;
        switch (b) {
            case 0:
                return ((vv4) iterable).a[i].iterator();
            default:
                return ((r06) iterable).get(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv4(vv4 vv4Var, int i) {
        super(i, 0);
        this.e = vv4Var;
    }
}
