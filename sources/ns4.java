// default package

import android.os.Bundle;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ns4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dac b;

    public /* synthetic */ ns4(dac dacVar, byte b) {
        this.a = b;
        this.b = dacVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dac dacVar = this.b;
        switch (b) {
            case 0:
                if (dacVar.getParentLayout() != null) {
                    dacVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", dacVar.a);
                    gw1 gw1Var = new gw1(bundle);
                    gw1Var.La = true;
                    dacVar.presentFragment(gw1Var);
                    break;
                }
                break;
            case 1:
                dacVar.z0();
                dacVar.D0();
                break;
            case 2:
                dacVar.z0();
                break;
            case 3:
                dacVar.T0(true);
                break;
            case 4:
                dacVar.B0 = null;
                dacVar.a1(true, false);
                break;
            case 5:
                dacVar.finishPreviewFragment();
                break;
            default:
                dacVar.O.postOnAnimation(new ns4(dacVar, (byte) 2));
                break;
        }
    }
}
