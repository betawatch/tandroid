// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tv3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv3 b;

    public /* synthetic */ tv3(uv3 uv3Var, byte b) {
        this.a = b;
        this.b = uv3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uv3 uv3Var = this.b;
        switch (b) {
            case 0:
                if (uv3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) uv3Var.getParent()).removeView(uv3Var);
                    break;
                }
                break;
            default:
                uv3Var.a();
                break;
        }
    }
}
