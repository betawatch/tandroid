// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ej implements re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d8f b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ ej(byte b, d8f d8fVar, boolean[] zArr) {
        this.a = b;
        this.b = d8fVar;
        this.c = zArr;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        d8f d8fVar = this.b;
        switch (b) {
            case 0:
                d8fVar.a(Boolean.valueOf(zArr[0]));
                break;
            default:
                d8fVar.a(Boolean.TRUE);
                zArr[0] = true;
                zeVar.dismiss();
                break;
        }
    }
}
