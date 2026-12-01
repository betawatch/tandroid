// default package

import android.os.Bundle;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pq4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w4c b;

    public /* synthetic */ pq4(w4c w4cVar, byte b) {
        this.a = b;
        this.b = w4cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w4c w4cVar = this.b;
        switch (b) {
            case 0:
                if (w4cVar.getParentLayout() != null) {
                    w4cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", w4cVar.a);
                    ov1 ov1Var = new ov1(bundle);
                    ov1Var.Ia = true;
                    w4cVar.presentFragment(ov1Var);
                    break;
                }
                break;
            case 1:
                w4cVar.x0();
                w4cVar.B0();
                break;
            case 2:
                w4cVar.x0();
                break;
            case 3:
                w4cVar.R0(true);
                break;
            case 4:
                w4cVar.B0 = null;
                w4cVar.Y0(true, false);
                break;
            case 5:
                w4cVar.finishPreviewFragment();
                break;
            default:
                w4cVar.O.postOnAnimation(new pq4(w4cVar, (byte) 2));
                break;
        }
    }
}
