// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bue implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fue b;

    public /* synthetic */ bue(fue fueVar, byte b) {
        this.a = b;
        this.b = fueVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fue fueVar = this.b;
        switch (b) {
            case 0:
                ik2 ik2Var = fueVar.a;
                if (ik2Var.getParent() instanceof View) {
                    ((View) ik2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                fueVar.v();
                break;
        }
    }
}
