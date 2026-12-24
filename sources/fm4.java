// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class fm4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hm4 b;
    public final /* synthetic */ int[] c;

    public /* synthetic */ fm4(hm4 hm4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = hm4Var;
        this.c = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        hm4 hm4Var = this.b;
        switch (b) {
            case 0:
                hm4Var.q.add(Integer.valueOf(iArr[0]));
                break;
            default:
                hm4Var.q.remove(Integer.valueOf(iArr[0]));
                break;
        }
    }
}
