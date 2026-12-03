// default package

import android.os.Bundle;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hr4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q5c b;

    public /* synthetic */ hr4(q5c q5cVar, byte b) {
        this.a = b;
        this.b = q5cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q5c q5cVar = this.b;
        switch (b) {
            case 0:
                if (q5cVar.getParentLayout() != null) {
                    q5cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", q5cVar.a);
                    bw1 bw1Var = new bw1(bundle);
                    bw1Var.Ia = true;
                    q5cVar.presentFragment(bw1Var);
                    break;
                }
                break;
            case 1:
                q5cVar.y0();
                q5cVar.C0();
                break;
            case 2:
                q5cVar.y0();
                break;
            case 3:
                q5cVar.S0(true);
                break;
            case 4:
                q5cVar.B0 = null;
                q5cVar.Z0(true, false);
                break;
            case 5:
                q5cVar.finishPreviewFragment();
                break;
            default:
                q5cVar.O.postOnAnimation(new hr4(q5cVar, (byte) 2));
                break;
        }
    }
}
