// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class es3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fs3 b;

    public /* synthetic */ es3(fs3 fs3Var, byte b) {
        this.a = b;
        this.b = fs3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fs3 fs3Var = this.b;
        switch (b) {
            case 0:
                if (fs3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) fs3Var.getParent()).removeView(fs3Var);
                    break;
                }
                break;
            default:
                fs3Var.a();
                break;
        }
    }
}
