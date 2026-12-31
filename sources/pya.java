// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class pya implements rjf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ rjf c;
    public final /* synthetic */ yjf d;

    public /* synthetic */ pya(yjf yjfVar, boolean[] zArr, rjf rjfVar) {
        this.d = yjfVar;
        this.b = zArr;
        this.c = rjfVar;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        yjf yjfVar = this.d;
        rjf rjfVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (yjfVar != null) {
                    yjfVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                rjfVar.a(bool.booleanValue() ? "paid" : "failed", l);
                break;
            default:
                zArr[0] = true;
                rjfVar.a(bool.booleanValue() ? "paid" : "failed", l);
                if (yjfVar != null) {
                    yjfVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ pya(boolean[] zArr, rjf rjfVar, yjf yjfVar) {
        this.b = zArr;
        this.c = rjfVar;
        this.d = yjfVar;
    }
}
