// default package

import android.os.Bundle;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lic b;

    public /* synthetic */ jw4(lic licVar, byte b) {
        this.a = b;
        this.b = licVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lic licVar = this.b;
        switch (b) {
            case 0:
                if (licVar.getParentLayout() != null) {
                    licVar.L = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", licVar.a);
                    zw1 zw1Var = new zw1(bundle);
                    zw1Var.Pa = true;
                    licVar.presentFragment(zw1Var);
                    break;
                }
                break;
            case 1:
                licVar.G0();
                licVar.K0();
                break;
            case 2:
                licVar.G0();
                break;
            case 3:
                licVar.a1(true);
                break;
            case 4:
                licVar.E0 = null;
                licVar.h1(true, false);
                break;
            case 5:
                licVar.finishPreviewFragment();
                break;
            default:
                licVar.R.postOnAnimation(new jw4(licVar, (byte) 2));
                break;
        }
    }
}
