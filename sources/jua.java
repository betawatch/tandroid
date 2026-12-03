// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nua b;

    public /* synthetic */ jua(nua nuaVar, byte b) {
        this.a = b;
        this.b = nuaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wa waVar;
        kfc kfcVar;
        byte b = this.a;
        nua nuaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(nuaVar.n, DictationAsr.L()) && nuaVar.getParentActivity() != null && nuaVar.a != null) {
                    nuaVar.e0(nuaVar.getParentActivity());
                    nuaVar.a.g3.O(true);
                    nuaVar.f0();
                    break;
                } else if (nuaVar.w != DictationAsr.l() && (waVar = nuaVar.a) != null && (kfcVar = waVar.g3) != null) {
                    kfcVar.O(true);
                    break;
                } else {
                    nuaVar.h0();
                    break;
                }
                break;
            case 1:
                nuaVar.showDialog(new cq8((e) nuaVar, 8, true));
                break;
            default:
                nuaVar.h0();
                break;
        }
    }
}
