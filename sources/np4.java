// default package

import android.os.Bundle;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class np4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k2c b;

    public /* synthetic */ np4(k2c k2cVar, byte b) {
        this.a = b;
        this.b = k2cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k2c k2cVar = this.b;
        switch (b) {
            case 0:
                if (k2cVar.getParentLayout() != null) {
                    k2cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", k2cVar.a);
                    cv1 cv1Var = new cv1(bundle);
                    cv1Var.Ha = true;
                    k2cVar.presentFragment(cv1Var);
                    break;
                }
                break;
            case 1:
                k2cVar.x0();
                k2cVar.B0();
                break;
            case 2:
                k2cVar.x0();
                break;
            case 3:
                k2cVar.R0(true);
                break;
            case 4:
                k2cVar.B0 = null;
                k2cVar.Y0(true, false);
                break;
            case 5:
                k2cVar.finishPreviewFragment();
                break;
            default:
                k2cVar.O.postOnAnimation(new np4(k2cVar, (byte) 2));
                break;
        }
    }
}
