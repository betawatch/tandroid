// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class ks3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ls3 b;

    public /* synthetic */ ks3(ls3 ls3Var, byte b) {
        this.a = b;
        this.b = ls3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ls3 ls3Var = this.b;
        switch (b) {
            case 0:
                if (ls3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ls3Var.getParent()).removeView(ls3Var);
                    break;
                }
                break;
            default:
                ls3Var.a();
                break;
        }
    }
}
