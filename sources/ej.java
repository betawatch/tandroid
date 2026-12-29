// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ej implements re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ubf b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ ej(byte b, ubf ubfVar, boolean[] zArr) {
        this.a = b;
        this.b = ubfVar;
        this.c = zArr;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        ubf ubfVar = this.b;
        switch (b) {
            case 0:
                ubfVar.a(Boolean.valueOf(zArr[0]));
                break;
            default:
                ubfVar.a(Boolean.TRUE);
                zArr[0] = true;
                zeVar.dismiss();
                break;
        }
    }
}
