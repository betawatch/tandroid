// default package

import android.os.Bundle;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ms4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z9c b;

    public /* synthetic */ ms4(z9c z9cVar, byte b) {
        this.a = b;
        this.b = z9cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z9c z9cVar = this.b;
        switch (b) {
            case 0:
                if (z9cVar.getParentLayout() != null) {
                    z9cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", z9cVar.a);
                    gw1 gw1Var = new gw1(bundle);
                    gw1Var.La = true;
                    z9cVar.presentFragment(gw1Var);
                    break;
                }
                break;
            case 1:
                z9cVar.z0();
                z9cVar.D0();
                break;
            case 2:
                z9cVar.z0();
                break;
            case 3:
                z9cVar.T0(true);
                break;
            case 4:
                z9cVar.B0 = null;
                z9cVar.a1(true, false);
                break;
            case 5:
                z9cVar.finishPreviewFragment();
                break;
            default:
                z9cVar.O.postOnAnimation(new ms4(z9cVar, (byte) 2));
                break;
        }
    }
}
