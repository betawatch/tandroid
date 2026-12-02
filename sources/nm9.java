// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ nm9(yn9 yn9Var, int i, byte b) {
        this.a = b;
        this.b = yn9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yn9 yn9Var = this.b;
        switch (b) {
            case 0:
                yn9Var.l4(i);
                break;
            case 1:
                yn9Var.k4(i);
                break;
            case 2:
                yn9Var.m4(i);
                break;
            default:
                yn9Var.scrollBy(0, i);
                break;
        }
    }
}
