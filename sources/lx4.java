// default package

import android.os.Bundle;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class lx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gjc b;

    public /* synthetic */ lx4(gjc gjcVar, byte b) {
        this.a = b;
        this.b = gjcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gjc gjcVar = this.b;
        switch (b) {
            case 0:
                if (gjcVar.getParentLayout() != null) {
                    gjcVar.L = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", gjcVar.a);
                    wx1 wx1Var = new wx1(bundle);
                    wx1Var.Ra = true;
                    gjcVar.presentFragment(wx1Var);
                    break;
                }
                break;
            case 1:
                gjcVar.G0();
                gjcVar.K0();
                break;
            case 2:
                gjcVar.G0();
                break;
            case 3:
                gjcVar.a1(true);
                break;
            case 4:
                gjcVar.E0 = null;
                gjcVar.h1(true, false);
                break;
            case 5:
                gjcVar.finishPreviewFragment();
                break;
            default:
                gjcVar.R.postOnAnimation(new lx4(gjcVar, (byte) 2));
                break;
        }
    }
}
