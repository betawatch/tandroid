// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class ds3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ es3 b;

    public /* synthetic */ ds3(es3 es3Var, byte b) {
        this.a = b;
        this.b = es3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        es3 es3Var = this.b;
        switch (b) {
            case 0:
                if (es3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) es3Var.getParent()).removeView(es3Var);
                    break;
                }
                break;
            default:
                es3Var.a();
                break;
        }
    }
}
