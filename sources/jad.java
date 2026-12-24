// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jad implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oad b;
    public final /* synthetic */ int c;

    public /* synthetic */ jad(oad oadVar, int i, byte b) {
        this.a = b;
        this.b = oadVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        oad oadVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new jad(oadVar, i, (byte) 2));
                break;
            case 1:
                cn.g3(new jad(oadVar, i, (byte) 3));
                break;
            case 2:
                oadVar.c(i);
                break;
            default:
                oadVar.a(i);
                break;
        }
    }
}
