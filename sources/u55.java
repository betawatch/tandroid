// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u55 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jic b;

    public /* synthetic */ u55(jic jicVar, byte b) {
        this.a = b;
        this.b = jicVar;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        jic jicVar = this.b;
        switch (b) {
            case 0:
                jicVar.a((n65) obj, (String) obj2);
                break;
            default:
                jicVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
