// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class en4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jn4 b;
    public final /* synthetic */ bn9 c;

    public /* synthetic */ en4(jn4 jn4Var, bn9 bn9Var, byte b) {
        this.a = b;
        this.b = jn4Var;
        this.c = bn9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bn9 bn9Var = this.c;
        jn4 jn4Var = this.b;
        jn4Var.getClass();
        switch (b) {
            case 0:
                ol.e3(new en4(jn4Var, bn9Var, (byte) 1), 320L);
                break;
            default:
                bn9Var.a(new wl3(jn4Var, (byte) 9));
                break;
        }
    }
}
