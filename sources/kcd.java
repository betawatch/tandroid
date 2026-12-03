// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
                ((dh0) obj).a(new ru2(16, null, null));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kcd(ocd ocdVar, xcd xcdVar, dh0 dh0Var) {
        super(xcdVar);
        this.c = dh0Var;
    }
}
