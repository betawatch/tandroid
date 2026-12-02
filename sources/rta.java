// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
