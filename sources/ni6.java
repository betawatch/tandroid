// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ni6(ui6 ui6Var, int i, byte b) {
        this.a = b;
        this.b = ui6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ui6 ui6Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new ni6(ui6Var, i, (byte) 1));
                break;
            case 1:
                ui6Var.z(i);
                break;
            default:
                ui6Var.f.f[i].E(1.0f);
                break;
        }
    }
}
