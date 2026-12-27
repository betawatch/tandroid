// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pve implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tve b;

    public /* synthetic */ pve(tve tveVar, byte b) {
        this.a = b;
        this.b = tveVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tve tveVar = this.b;
        switch (b) {
            case 0:
                jk2 jk2Var = tveVar.a;
                if (jk2Var.getParent() instanceof View) {
                    ((View) jk2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                tveVar.v();
                break;
        }
    }
}
