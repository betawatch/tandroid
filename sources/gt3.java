// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ht3 b;

    public /* synthetic */ gt3(ht3 ht3Var, byte b) {
        this.a = b;
        this.b = ht3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ht3 ht3Var = this.b;
        switch (b) {
            case 0:
                if (ht3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ht3Var.getParent()).removeView(ht3Var);
                    break;
                }
                break;
            default:
                ht3Var.a();
                break;
        }
    }
}
