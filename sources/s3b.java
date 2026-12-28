// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class s3b implements w7f {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ w7f c;
    public final /* synthetic */ d8f d;

    public /* synthetic */ s3b(d8f d8fVar, boolean[] zArr, w7f w7fVar) {
        this.d = d8fVar;
        this.b = zArr;
        this.c = w7fVar;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        d8f d8fVar = this.d;
        w7f w7fVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (d8fVar != null) {
                    d8fVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                w7fVar.a(bool.booleanValue() ? "paid" : "failed", l);
                break;
            default:
                zArr[0] = true;
                w7fVar.a(bool.booleanValue() ? "paid" : "failed", l);
                if (d8fVar != null) {
                    d8fVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ s3b(boolean[] zArr, w7f w7fVar, d8f d8fVar) {
        this.b = zArr;
        this.c = w7fVar;
        this.d = d8fVar;
    }
}
