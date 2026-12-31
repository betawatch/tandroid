// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class f75 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rjf b;

    public /* synthetic */ f75(rjf rjfVar, byte b) {
        this.a = b;
        this.b = rjfVar;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        rjf rjfVar = this.b;
        switch (b) {
            case 0:
                rjfVar.a((v75) obj, (String) obj2);
                break;
            default:
                rjfVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
