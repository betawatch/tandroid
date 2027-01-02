// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class cm4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jm4 b;

    public /* synthetic */ cm4(jm4 jm4Var, byte b) {
        this.a = b;
        this.b = jm4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jm4 jm4Var = this.b;
        switch (b) {
            case 0:
                jm4Var.t();
                if (jm4Var.b.j()) {
                    pm.i3(this, 500L);
                    break;
                }
                break;
            default:
                if (!jm4Var.b.z()) {
                    jm4Var.y = false;
                    jm4Var.q(false);
                    jm4Var.A = false;
                    break;
                } else {
                    pm.i3(this, 1500L);
                    break;
                }
        }
    }
}
