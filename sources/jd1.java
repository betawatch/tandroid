// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jd1 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nlb b;

    public /* synthetic */ jd1(nlb nlbVar, byte b) {
        this.a = b;
        this.b = nlbVar;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        nlb nlbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                nlbVar.setPeriod(num.intValue());
                zmc zmcVar = nlbVar.B1;
                if (zmcVar != null) {
                    zmcVar.a(num);
                    break;
                }
                break;
            default:
                zmc zmcVar2 = nlbVar.C1;
                if (zmcVar2 != null) {
                    zmcVar2.a(num);
                    break;
                }
                break;
        }
    }
}
