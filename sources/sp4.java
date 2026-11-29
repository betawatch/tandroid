// default package

import android.os.Bundle;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sp4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u2c b;

    public /* synthetic */ sp4(u2c u2cVar, byte b) {
        this.a = b;
        this.b = u2cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u2c u2cVar = this.b;
        switch (b) {
            case 0:
                if (u2cVar.getParentLayout() != null) {
                    u2cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", u2cVar.a);
                    zv1 zv1Var = new zv1(bundle);
                    zv1Var.Ha = true;
                    u2cVar.presentFragment(zv1Var);
                    break;
                }
                break;
            case 1:
                u2cVar.y0();
                u2cVar.C0();
                break;
            case 2:
                u2cVar.y0();
                break;
            case 3:
                u2cVar.S0(true);
                break;
            case 4:
                u2cVar.B0 = null;
                u2cVar.Z0(true, false);
                break;
            case 5:
                u2cVar.finishPreviewFragment();
                break;
            default:
                u2cVar.O.postOnAnimation(new sp4(u2cVar, (byte) 2));
                break;
        }
    }
}
