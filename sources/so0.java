// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class so0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hp0 b;

    public /* synthetic */ so0(hp0 hp0Var, byte b) {
        this.a = b;
        this.b = hp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hp0 hp0Var = this.b;
        switch (b) {
            case 0:
                hp0Var.a(null);
                break;
            default:
                pm.h3(new so0(hp0Var, (byte) 0));
                break;
        }
    }
}
