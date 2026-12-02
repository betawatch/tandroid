// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c28 b;
    public final /* synthetic */ zu9 c;

    public /* synthetic */ h18(c28 c28Var, zu9 zu9Var, byte b) {
        this.a = b;
        this.b = c28Var;
        this.c = zu9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zu9 zu9Var = this.c;
        c28 c28Var = this.b;
        switch (b) {
            case 0:
                c28Var.E0(zu9Var, true);
                break;
            default:
                c28Var.D0(zu9Var);
                break;
        }
    }
}
