// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c62 b;
    public final /* synthetic */ sn5 c;

    public /* synthetic */ u52(c62 c62Var, sn5 sn5Var, byte b) {
        this.a = b;
        this.b = c62Var;
        this.c = sn5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sn5 sn5Var = this.c;
        c62 c62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((rn2) sn5Var).w();
                } catch (Exception unused) {
                }
                ol.d3(new u52(c62Var, sn5Var, (byte) 1));
                break;
            default:
                c62Var.i0(sn5Var);
                break;
        }
    }
}
