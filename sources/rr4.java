// default package

import android.os.Bundle;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rr4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f7c b;

    public /* synthetic */ rr4(f7c f7cVar, byte b) {
        this.a = b;
        this.b = f7cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f7c f7cVar = this.b;
        switch (b) {
            case 0:
                if (f7cVar.getParentLayout() != null) {
                    f7cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", f7cVar.a);
                    bw1 bw1Var = new bw1(bundle);
                    bw1Var.Ia = true;
                    f7cVar.presentFragment(bw1Var);
                    break;
                }
                break;
            case 1:
                f7cVar.y0();
                f7cVar.C0();
                break;
            case 2:
                f7cVar.y0();
                break;
            case 3:
                f7cVar.S0(true);
                break;
            case 4:
                f7cVar.B0 = null;
                f7cVar.Z0(true, false);
                break;
            case 5:
                f7cVar.finishPreviewFragment();
                break;
            default:
                f7cVar.O.postOnAnimation(new rr4(f7cVar, (byte) 2));
                break;
        }
    }
}
