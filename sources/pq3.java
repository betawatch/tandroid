// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class pq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vq3 b;

    public /* synthetic */ pq3(vq3 vq3Var, byte b) {
        this.a = b;
        this.b = vq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vq3 vq3Var = this.b;
        switch (b) {
            case 0:
                vq3Var.b();
                break;
            case 1:
                vq3Var.e = false;
                sq3 sq3Var = vq3Var.s;
                if (sq3Var != null) {
                    sq3Var.a(true);
                    vq3Var.s = null;
                }
                uq3 uq3Var = vq3Var.n;
                if (uq3Var != null) {
                    uq3Var.a();
                }
                vq3Var.c = false;
                vq3Var.d();
                break;
            default:
                if (vq3Var.c && vq3Var.r != null) {
                    vq3Var.n.b(R.raw.error, 3500, md6.N0("VideoConvertFail"));
                    vq3Var.c = false;
                    vq3Var.d();
                    break;
                }
                break;
        }
    }
}
