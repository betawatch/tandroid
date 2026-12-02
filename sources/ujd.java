// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ujd extends zq2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ br2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ujd(br2 br2Var, byte b) {
        super(br2Var, (char) 0);
        this.f = b;
        this.h = br2Var;
    }

    @Override // zq2
    public final Object b(int i) {
        byte b = this.f;
        br2 br2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = br2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new ukd(br2Var, i);
            default:
                Object[] objArr2 = br2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
