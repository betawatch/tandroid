// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class gd1 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rjb b;

    public /* synthetic */ gd1(rjb rjbVar, byte b) {
        this.a = b;
        this.b = rjbVar;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        rjb rjbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                rjbVar.setPeriod(num.intValue());
                xkc xkcVar = rjbVar.B1;
                if (xkcVar != null) {
                    xkcVar.a(num);
                    break;
                }
                break;
            default:
                xkc xkcVar2 = rjbVar.C1;
                if (xkcVar2 != null) {
                    xkcVar2.a(num);
                    break;
                }
                break;
        }
    }
}
