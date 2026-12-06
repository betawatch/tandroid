// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class q99 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mp0 b;
    public final /* synthetic */ g99 c;

    public /* synthetic */ q99(mp0 mp0Var, g99 g99Var, byte b) {
        this.a = b;
        this.b = mp0Var;
        this.c = g99Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g99 g99Var = this.c;
        mp0 mp0Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new q99(mp0Var, g99Var, (byte) 1));
                break;
            default:
                mp0Var.removeView(g99Var);
                break;
        }
    }
}
