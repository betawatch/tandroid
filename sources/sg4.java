// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class sg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ug4 b;
    public final /* synthetic */ int[] c;

    public /* synthetic */ sg4(ug4 ug4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = ug4Var;
        this.c = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        ug4 ug4Var = this.b;
        switch (b) {
            case 0:
                ug4Var.q.add(Integer.valueOf(iArr[0]));
                break;
            default:
                ug4Var.q.remove(Integer.valueOf(iArr[0]));
                break;
        }
    }
}
