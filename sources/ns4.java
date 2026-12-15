// default package

import android.os.Bundle;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ns4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bac b;

    public /* synthetic */ ns4(bac bacVar, byte b) {
        this.a = b;
        this.b = bacVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bac bacVar = this.b;
        switch (b) {
            case 0:
                if (bacVar.getParentLayout() != null) {
                    bacVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", bacVar.a);
                    gw1 gw1Var = new gw1(bundle);
                    gw1Var.La = true;
                    bacVar.presentFragment(gw1Var);
                    break;
                }
                break;
            case 1:
                bacVar.z0();
                bacVar.D0();
                break;
            case 2:
                bacVar.z0();
                break;
            case 3:
                bacVar.T0(true);
                break;
            case 4:
                bacVar.B0 = null;
                bacVar.a1(true, false);
                break;
            case 5:
                bacVar.finishPreviewFragment();
                break;
            default:
                bacVar.O.postOnAnimation(new ns4(bacVar, (byte) 2));
                break;
        }
    }
}
