// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dl6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ll6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ dl6(ll6 ll6Var, int i, byte b) {
        this.a = b;
        this.b = ll6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ll6 ll6Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new dl6(ll6Var, i, (byte) 1));
                break;
            case 1:
                ll6Var.z(i);
                break;
            default:
                ll6Var.f.f[i].E(1.0f);
                break;
        }
    }
}
