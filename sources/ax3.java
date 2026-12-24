// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ax3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bx3 b;

    public /* synthetic */ ax3(bx3 bx3Var, byte b) {
        this.a = b;
        this.b = bx3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bx3 bx3Var = this.b;
        switch (b) {
            case 0:
                if (bx3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) bx3Var.getParent()).removeView(bx3Var);
                    break;
                }
                break;
            default:
                bx3Var.a();
                break;
        }
    }
}
