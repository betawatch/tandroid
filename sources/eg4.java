// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class eg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg4 b;
    public final /* synthetic */ int[] c;

    public /* synthetic */ eg4(gg4 gg4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = gg4Var;
        this.c = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        gg4 gg4Var = this.b;
        switch (b) {
            case 0:
                gg4Var.q.add(Integer.valueOf(iArr[0]));
                break;
            default:
                gg4Var.q.remove(Integer.valueOf(iArr[0]));
                break;
        }
    }
}
