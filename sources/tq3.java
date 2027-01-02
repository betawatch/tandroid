// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class tq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uq3 b;

    public /* synthetic */ tq3(uq3 uq3Var, byte b) {
        this.a = b;
        this.b = uq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uq3 uq3Var = this.b;
        switch (b) {
            case 0:
                if (uq3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) uq3Var.getParent()).removeView(uq3Var);
                    break;
                }
                break;
            default:
                uq3Var.a();
                break;
        }
    }
}
