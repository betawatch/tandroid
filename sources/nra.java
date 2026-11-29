// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nra implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rra b;

    public /* synthetic */ nra(rra rraVar, byte b) {
        this.a = b;
        this.b = rraVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wa waVar;
        ncc nccVar;
        byte b = this.a;
        rra rraVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(rraVar.n, DictationAsr.I()) && rraVar.getParentActivity() != null && rraVar.a != null) {
                    rraVar.e0(rraVar.getParentActivity());
                    rraVar.a.g3.O(true);
                    break;
                } else if (rraVar.s != DictationAsr.l() && (waVar = rraVar.a) != null && (nccVar = waVar.g3) != null) {
                    nccVar.O(true);
                    break;
                } else {
                    rraVar.g0();
                    break;
                }
            default:
                rraVar.showDialog(new jn8((e) rraVar, 8, true));
                break;
        }
    }
}
