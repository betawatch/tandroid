// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gd1 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wjb b;

    public /* synthetic */ gd1(wjb wjbVar, byte b) {
        this.a = b;
        this.b = wjbVar;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        wjb wjbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                wjbVar.setPeriod(num.intValue());
                glc glcVar = wjbVar.B1;
                if (glcVar != null) {
                    glcVar.a(num);
                    break;
                }
                break;
            default:
                glc glcVar2 = wjbVar.C1;
                if (glcVar2 != null) {
                    glcVar2.a(num);
                    break;
                }
                break;
        }
    }
}
