// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qyd extends zs2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ bt2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qyd(bt2 bt2Var, byte b) {
        super(bt2Var, (char) 0);
        this.f = b;
        this.h = bt2Var;
    }

    @Override // zs2
    public final Object b(int i) {
        byte b = this.f;
        bt2 bt2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = bt2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new ozd(bt2Var, i);
            default:
                Object[] objArr2 = bt2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
