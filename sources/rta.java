// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vta b;

    public /* synthetic */ rta(vta vtaVar, byte b) {
        this.a = b;
        this.b = vtaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        va vaVar;
        qec qecVar;
        byte b = this.a;
        vta vtaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(vtaVar.n, DictationAsr.I()) && vtaVar.getParentActivity() != null && vtaVar.a != null) {
                    vtaVar.e0(vtaVar.getParentActivity());
                    vtaVar.a.g3.O(true);
                    break;
                } else if (vtaVar.s != DictationAsr.l() && (vaVar = vtaVar.a) != null && (qecVar = vaVar.g3) != null) {
                    qecVar.O(true);
                    break;
                } else {
                    vtaVar.g0();
                    break;
                }
            default:
                vtaVar.showDialog(new op8((e) vtaVar, 8, true));
                break;
        }
    }
}
