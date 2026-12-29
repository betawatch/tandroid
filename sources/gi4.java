// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class gi4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii4 b;
    public final /* synthetic */ int[] c;

    public /* synthetic */ gi4(ii4 ii4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = ii4Var;
        this.c = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        ii4 ii4Var = this.b;
        switch (b) {
            case 0:
                ii4Var.q.add(Integer.valueOf(iArr[0]));
                break;
            default:
                ii4Var.q.remove(Integer.valueOf(iArr[0]));
                break;
        }
    }
}
