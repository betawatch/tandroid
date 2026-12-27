// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qrd implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ atd b;

    public /* synthetic */ qrd(atd atdVar, byte b) {
        this.a = b;
        this.b = atdVar;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        atd atdVar = this.b;
        switch (b) {
            case 0:
                atdVar.s1 = ((Float) obj).floatValue();
                atdVar.C0.invalidate();
                atdVar.f1();
                break;
            case 1:
                atdVar.a2 = (goc) obj;
                atdVar.Z1 = true;
                atdVar.u1(true);
                atdVar.Y1 = false;
                break;
            default:
                atdVar.g1((tj1) obj);
                break;
        }
    }
}
