// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class se1 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dub b;

    public /* synthetic */ se1(dub dubVar, byte b) {
        this.a = b;
        this.b = dubVar;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        dub dubVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                dubVar.setPeriod(num.intValue());
                ege egeVar = dubVar.E1;
                if (egeVar != null) {
                    egeVar.a(num);
                    break;
                }
                break;
            default:
                ege egeVar2 = dubVar.F1;
                if (egeVar2 != null) {
                    egeVar2.a(num);
                    break;
                }
                break;
        }
    }
}
