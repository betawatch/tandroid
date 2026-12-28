// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ d8f c;

    public /* synthetic */ lj9(o5b o5bVar, boolean[] zArr, d8f d8fVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = d8fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d8f d8fVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && d8fVar != null) {
                    zArr[0] = true;
                    d8fVar.a(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0] && d8fVar != null) {
                    zArr[0] = true;
                    d8fVar.a(Boolean.TRUE);
                }
                nm.i3(new yt6((byte) 17), 220L);
                break;
            default:
                if (!zArr[0] && d8fVar != null) {
                    d8fVar.a("cancelled");
                    zArr[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ lj9(byte b, d8f d8fVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = d8fVar;
    }
}
