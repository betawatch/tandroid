// default package

import android.os.Bundle;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h2e b;

    public /* synthetic */ gx4(h2e h2eVar, byte b) {
        this.a = b;
        this.b = h2eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h2e h2eVar = this.b;
        switch (b) {
            case 0:
                if (h2eVar.getParentLayout() != null) {
                    h2eVar.L = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", h2eVar.a);
                    qx1 qx1Var = new qx1(bundle);
                    qx1Var.Sa = true;
                    h2eVar.presentFragment(qx1Var);
                    break;
                }
                break;
            case 1:
                h2eVar.G0();
                h2eVar.K0();
                break;
            case 2:
                h2eVar.G0();
                break;
            case 3:
                h2eVar.a1(true);
                break;
            case 4:
                h2eVar.E0 = null;
                h2eVar.h1(true, false);
                break;
            case 5:
                h2eVar.finishPreviewFragment();
                break;
            default:
                h2eVar.R.postOnAnimation(new gx4(h2eVar, (byte) 2));
                break;
        }
    }
}
