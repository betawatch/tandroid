// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class kcd extends ycd {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kcd(lcd lcdVar, lcd lcdVar2) {
        super(lcdVar2);
        this.c = lcdVar;
    }

    @Override // ycd
    public final void a() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((lcd) obj).F0(1);
                break;
            default:
                ((eh0) obj).a(new su2(16, null, null));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kcd(ocd ocdVar, xcd xcdVar, eh0 eh0Var) {
        super(xcdVar);
        this.c = eh0Var;
    }
}
