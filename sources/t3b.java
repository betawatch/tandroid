// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t3b implements qkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ qkc c;
    public final /* synthetic */ xkc d;

    public /* synthetic */ t3b(xkc xkcVar, boolean[] zArr, qkc qkcVar) {
        this.d = xkcVar;
        this.b = zArr;
        this.c = qkcVar;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        xkc xkcVar = this.d;
        qkc qkcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (xkcVar != null) {
                    xkcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                qkcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                break;
            default:
                zArr[0] = true;
                qkcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                if (xkcVar != null) {
                    xkcVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ t3b(boolean[] zArr, qkc qkcVar, xkc xkcVar) {
        this.b = zArr;
        this.c = qkcVar;
        this.d = xkcVar;
    }
}
